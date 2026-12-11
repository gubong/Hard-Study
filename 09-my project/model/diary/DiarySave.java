package command.diary;

import java.time.LocalDate;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;
import dao.DiaryDAO;
import dto.DiaryDTO;
import dto.ProDto;
import dto.Mood;
import service.AiService;

/**
 * 일기 저장 (diary 컨트롤러의 gubun=save 에서 호출)
 * 일기 INSERT → AI 분석 → 점수·위로글 UPDATE 한 뒤, common_alert.jsp 가 쓸 메시지/이동 주소를 request 에 담는다.
 */
public class DiarySave implements CommonExecute {

    // ★ common_alert.jsp 가 읽는 attribute 이름이 다르면 alert() 안의 "msg", "url" 만 고치세요
    // ★ 프로젝트 주소에 맞게 수정
    private static final String LOGIN_URL      = "login.jsp";           // 로그인이 안 된 경우 이동할 곳
    private static final String WRITE_URL      = "diary?gubun=today";   // 오류가 났을 때 돌아갈 오늘기록 화면
 //   private static final String AFTER_SAVE_URL = "diary?gubun=view";   // 저장 후 이동 (일기 상세를 만들면 "diary?gubun=view&date=" + date 로 변경)

    @Override
    public void execute(HttpServletRequest request) {
        // 1) 로그인 확인: 내 친구코드는 반드시 세션에서 꺼낸다 (요청 값은 조작될 수 있음)
        String myCode = loginFriendCode(request);
        if (myCode == null) {
            alert(request, "로그인이 필요해요.", LOGIN_URL);
            return;
        }

        // 2) 폼 값 받기 (today.jsp 의 name 값과 같아야 함)
        String title   = trim(request.getParameter("title"));
        String content = trim(request.getParameter("content"));
        String mood    = trim(request.getParameter("mood")).toUpperCase();          // sun → SUN
        String openYn  = "Y".equals(request.getParameter("visibility")) ? "Y" : "N";  // 기본은 비공개
        String dateStr = trim(request.getParameter("date"));                        // 2026-11-11 (없으면 오늘)

        // 3) 검증
        if (title.isEmpty() || title.length() > 100) {
            alert(request, "제목은 1~100자로 입력해 주세요.", WRITE_URL);
            return;
        }
        if (content.isEmpty() || content.length() > 5000) {
            alert(request, "내용은 1~5000자로 입력해 주세요.", WRITE_URL);
            return;
        }
        if (Mood.of(mood) == null) {
            alert(request, "오늘의 날씨(기분)를 선택해 주세요.", WRITE_URL);
            return;
        }
        LocalDate date;
        try {
            date = dateStr.isEmpty() ? LocalDate.now() : LocalDate.parse(dateStr);
        } catch (Exception e) {
            alert(request, "날짜 형식이 올바르지 않아요.", WRITE_URL);
            return;
        }
        if (date.isAfter(LocalDate.now())) {
            alert(request, "미래 날짜의 일기는 쓸 수 없어요.", WRITE_URL);
            return;
        }

        // 4) 일기를 먼저 저장 (AI 가 실패해도 일기는 남도록)
        DiaryDTO dto = new DiaryDTO();
        dto.setFriendCode(myCode);
        dto.setDiaryDate(java.sql.Date.valueOf(date));    // 시간 없는 날짜 (DB CHECK 통과)
        dto.setTitle(title);
        dto.setContent(content);
        dto.setMood(mood);
        dto.setOpenYn(openYn);

        DiaryDAO dao = new DiaryDAO();
        int result = dao.insert(dto);
        if (result == -1) {
        	int result2 = dao.update(dto);
        	if(result2 == 0) {
        		alert(request,"오류에요 권구봉에게 문의하세요",WRITE_URL);
        		return;
        	}
            alert(request, "오늘 일기 수정저장했어요", WRITE_URL);
        }
        if (result == 0) {
            alert(request, "저장하지 못했어요. 잠시 후 다시 시도해 주세요.", WRITE_URL);
            return;
        }

        // 5) AI 분석 → 점수·위로글 저장 (실패해도 일기는 이미 저장됨, 점수·위로글만 NULL 로 남음)
        try {
            AiService.AiResult ai = AiService.analyze(title, content, Mood.labelOf(mood));
            dao.updateAnalysis(myCode, dto.getDiaryDate(), ai.getScore(), ai.getComfort());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // 6) 완료 안내 후 이동
        String AFTER_SAVE_URL = "diary?gubun=view&date=" + date;
        alert(request, "일기를 저장했어요.", AFTER_SAVE_URL);
    }

    /** 세션에 담긴 로그인 회원(MemberDTO)의 친구코드. 로그인 안 했으면 null */
    private String loginFriendCode(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return null;
        }
        Object user = session.getAttribute("loginUser");     // ★ 로그인할 때 세션에 넣는 이름이 다르면 수정
        return (user instanceof ProDto) ? ((ProDto) user).getFriendCode() : null;
    }

    /** common_alert.jsp 에 보여줄 메시지와 이동 주소 */
    private void alert(HttpServletRequest request, String msg, String url) {
        request.setAttribute("msg", msg);
        request.setAttribute("url", url);
    }

    private String trim(String s) {
        return s == null ? "" : s.trim();
    }
}
