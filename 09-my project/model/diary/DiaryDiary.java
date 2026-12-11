package command.diary;

import java.text.SimpleDateFormat;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;
import dao.DiaryDAO;
import dto.DiaryDTO;
import dto.Mood;
import dto.ProDto;

/**
 * 다이어리 목록 (diary 컨트롤러의 gubun=diary)
 *
 * 방식: 일기를 DB 에서 "전부" 가져온 다음, 자바에서 조건에 맞는 것만 골라낸다.
 *
 * 받는 값 (없으면 기본값)
 *   ym          보여줄 달 (2026-11)       기본: 이번 달
 *   mood        감정 (SUN CLOUD LEAF RAIN) 기본: 전체
 *   page        페이지 번호               기본: 1
 *   search      검색어 (있으면 달과 상관없이 전체에서 검색)
 *   friendCode  친구의 일기를 볼 때만 (없으면 내 일기)
 */
public class DiaryDiary implements CommonExecute {

    private static final int PAGE_SIZE   = 9;   // 한 화면에 보여줄 일기 수
    private static final int PAGE_WINDOW = 5;   // 아래 페이지 번호를 몇 개씩 보여줄지

    @Override
    public void execute(HttpServletRequest request) {
    	String name =  request.getParameter("name");
        // ───────── 0. 로그인 확인 ─────────
        HttpSession session = request.getSession(false);
        ProDto login = (session == null) ? null : (ProDto) session.getAttribute("loginUser");
        if (login == null) {
            System.out.println("로그인 세션이 없습니다.");
            request.setAttribute("arr", new ArrayList<DiaryDTO>());
            return;
        }
        String myCode = login.getFriendCode();

        // ───────── 1. 화면에서 받은 값 정리 ─────────
        String owner = trim(request.getParameter("friendCode"));   // 누구의 일기?
        if (owner.isEmpty()) {
            owner = myCode;                                         // 안 보냈으면 내 일기
        }
        boolean isMine = owner.equals(myCode);
        
        String search = trim(request.getParameter("search"));
        boolean searching = !search.isEmpty();

        String mood = trim(request.getParameter("mood")).toUpperCase();
        if (Mood.of(mood) == null) {
            mood = "";                                              // 이상한 값이면 '전체'
        }

        int page;
        try {
            page = Integer.parseInt(request.getParameter("page"));
        } catch (Exception e) {
            page = 1;                                               // 없거나 숫자가 아니면 1페이지
        }

        YearMonth ym;
        try {
            ym = YearMonth.parse(request.getParameter("ym"));       // "2026-11"
        } catch (Exception e) {
            ym = YearMonth.now();                                   // 없으면 이번 달
        }

        // ───────── 2. DB 에서 일기를 전부 가져오기 (오래된 순) ─────────
        DiaryDAO dao = new DiaryDAO();
        ArrayList<DiaryDTO> all;
        if (isMine) {
            all = dao.getDiary(myCode);                  // 내 일기 전부
        } else {
            all = dao.getFriendDiary(owner, myCode);     // 친구의 일기 (공개 + 친구 관계인 것만)
        }

        // ───────── 3. 번호 붙이기: 가장 오래된 일기가 1번 ─────────
        for (int i = 0; i < all.size(); i++) {
            all.get(i).setNo(i + 1);
        }

        // ───────── 4. 1단계로 거르기: 달(또는 검색어) ─────────
        SimpleDateFormat monthFormat = new SimpleDateFormat("yyyy-MM");
        ArrayList<DiaryDTO> base = new ArrayList<DiaryDTO>();
        for (DiaryDTO d : all) {
            if (searching) {
                // 검색 중이면: 제목이나 내용에 검색어가 들어 있는 것 (달은 상관없음)
                boolean inTitle = d.getTitle().toLowerCase().contains(search.toLowerCase());
                boolean inContent = d.getContent().toLowerCase().contains(search.toLowerCase());
                if (!inTitle && !inContent) {
                    continue;                            // 둘 다 아니면 건너뛰기
                }
            } else {
                // 평소에는: 선택한 달의 일기만
                String diaryMonth = monthFormat.format(d.getDiaryDate());   // 예: "2026-11"
                if (!diaryMonth.equals(ym.toString())) {
                    continue;
                }
            }
            base.add(d);
        }

        // ───────── 5. 감정별 개수 세기 (위쪽 감정 칩에 보여줄 숫자) ─────────
        Map<String, Integer> moodCnt = new HashMap<String, Integer>();
        for (DiaryDTO d : base) {
            Integer count = moodCnt.get(d.getMood());
            moodCnt.put(d.getMood(), count == null ? 1 : count + 1);
        }
        int allCnt = base.size();

        // ───────── 6. 2단계로 거르기: 선택한 감정 ─────────
        ArrayList<DiaryDTO> filtered = new ArrayList<DiaryDTO>();
        for (DiaryDTO d : base) {
            if (!mood.isEmpty() && !mood.equals(d.getMood())) {
                continue;                                // 다른 감정이면 건너뛰기
            }
            filtered.add(d);
        }

        // ───────── 7. 최신 일기가 위로 오게 뒤집기 ─────────
        Collections.reverse(filtered);

        // ───────── 8. 9개씩 나눠서 요청한 페이지만 꺼내기 ─────────
        int total = filtered.size();
        int totalPages = Math.max(1, (total + PAGE_SIZE - 1) / PAGE_SIZE);   // 올림 계산
        if (page < 1) {
            page = 1;
        }
        if (page > totalPages) {
            page = totalPages;
        }
        int from = (page - 1) * PAGE_SIZE;
        int to = Math.min(from + PAGE_SIZE, total);
        ArrayList<DiaryDTO> arr = new ArrayList<DiaryDTO>(filtered.subList(from, to));

        // 아래 페이지 번호 창 (현재 페이지가 가운데 오게)
        int pageEnd = Math.min(totalPages, Math.max(1, page - PAGE_WINDOW / 2) + PAGE_WINDOW - 1);
        int pageStart = Math.max(1, pageEnd - PAGE_WINDOW + 1);

        // ───────── 9. 화면(diary.jsp)에 넘기기 ─────────
        request.setAttribute("arr", arr);                    // 이번 페이지에 보여줄 일기들
        request.setAttribute("total", total);                // 조건에 맞는 전체 개수
        request.setAttribute("ym", ym.toString());           // 2026-11
        request.setAttribute("ymText", ym.getYear() + "년 " + ym.getMonthValue() + "월");
        request.setAttribute("prevYm", ym.minusMonths(1).toString());
        request.setAttribute("nextYm", ym.plusMonths(1).toString());
        request.setAttribute("hasNext", ym.isBefore(YearMonth.now()));   // 이번 달 다음으로는 못 가게
        request.setAttribute("mood", mood);
        request.setAttribute("moodCnt", moodCnt);            // 화면에서 ${moodCnt['SUN']}
        request.setAttribute("allCnt", allCnt);
        request.setAttribute("page", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("pageStart", pageStart);
        request.setAttribute("pageEnd", pageEnd);
        request.setAttribute("search", search);
        request.setAttribute("searching", searching);
        request.setAttribute("isMine", isMine);
        request.setAttribute("friendCode", owner);
        request.setAttribute("name", name);
    }

    /** null 이면 빈 문자열, 앞뒤 공백 제거 */
    private String trim(String s) {
        return s == null ? "" : s.trim();
    }
}






/*
		//이 페이지로는 친추코드보내야함.
		String search = request.getParameter("search");
		String friendCode = request.getParameter("friendCode");
		DiaryDAO dao = new DiaryDAO();
		ArrayList<DiaryDTO> arr = new ArrayList<DiaryDTO>();
		HttpSession session = request.getSession();	
		ProDto dto = (ProDto)session.getAttribute("loginUser");
		if (dto == null) {
		    System.out.println("로그인 세션이 없습니다.");
		    return;
		}
		
		//페이지열릴때.
		if(search==null|| search.trim().equals("")) {
			if(friendCode ==null) {
				friendCode = dto.getFriendCode();
				System.out.println("로그인세션친구코드:"+friendCode);
				arr = dao.getDiary(friendCode);
			}else {
				arr = dao.getDiary(friendCode);
			}
		//검색버튼눌렀을떄.
		}else if(search != null) {
			friendCode = dto.getFriendCode(); //임시
			arr = dao.getDiarySearch(friendCode,search);
		}
		
		request.setAttribute("arr", arr);
*/

