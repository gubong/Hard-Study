package command.pro;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;
import dao.DiaryDAO;
import dto.DiaryDTO;
import dto.Mood;
import dto.ProDto;

/**
 * 메인(index) 화면용 데이터 준비  (pro 컨트롤러의 gubun=index)
 * 방식: 내 일기를 전부 가져온 다음, 자바에서 화면에 필요한 것만 골라서 request 에 담는다.
 *
 * 받는 값: ym (달력에 보여줄 달, 2026-11)  기본: 이번 달
 */
public class MainIndex implements CommonExecute {

    // 오늘 일기가 없거나 AI 위로글이 없을 때 보여줄 문구 (날짜에 따라 하나씩 돌려 씀)
    private static final String[] COMFORT = {
        "아직 하루가 다 가지 않았어요. 천천히, 당신의 속도대로 채워가요.",
        "오늘의 마음은 오늘만 기록할 수 있어요. 한 줄이면 충분해요.",
        "모든 날이 반짝일 필요는 없어요. 지나온 것만으로도 충분히 잘하고 있어요.",
        "잘 정리된 문장이 아니어도 괜찮아요. 떠오르는 생각부터 적어봐요."
    };

    private static final double CHART_W = 620;   // 그래프 가로 (diary SVG viewBox 와 같음)
    private static final double Y_BOTTOM = 188;  // 점수 0 의 y 좌표
    private static final double Y_PER_POINT = 1.76;  // 점수 1 당 y 이동량 (100점 → y=12)

    @Override
    public void execute(HttpServletRequest request) {
        LocalDate today = LocalDate.now();

        // 로그인 여부와 상관없이 필요한 값
        request.setAttribute("day", today.format(DateTimeFormatter.ofPattern("M월 d일 EEEE", Locale.KOREAN)));
        request.setAttribute("comfortFallback", COMFORT[today.getDayOfYear() % COMFORT.length]);

        // ───────── 0. 로그인 확인 ─────────
        HttpSession session = request.getSession(false);
        ProDto login = (session == null) ? null : (ProDto) session.getAttribute("loginUser");
        if (login == null) {
            request.setAttribute("loggedIn", false);     // index.jsp 가 로그인 안내를 보여줌
            return;
        }
        request.setAttribute("loggedIn", true);

        // ───────── 1. 내 일기를 전부 가져오기 (오래된 순) ─────────
        ArrayList<DiaryDTO> all = new DiaryDAO().getDiary(login.getFriendCode());

        // 날짜로 바로 찾을 수 있게 Map 에 담기
        Map<LocalDate, DiaryDTO> byDate = new HashMap<LocalDate, DiaryDTO>();
        for (DiaryDTO d : all) {
            byDate.put(toLocal(d), d);
        }

        // ───────── 2. 오늘의 날씨: 오늘 날짜의 일기 (없으면 null) ─────────
        DiaryDTO todayDiary = byDate.get(today);
        request.setAttribute("todayDiary", todayDiary);
        if (todayDiary != null) {
            request.setAttribute("moodText", moodText(todayDiary.getMood()));
            if (todayDiary.isAnalyzed()) {
                request.setAttribute("verdict", verdict(todayDiary.getScore()));
            }
        }

        // ───────── 3. 감정 캘린더 ─────────
        YearMonth ym;
        try {
            ym = YearMonth.parse(request.getParameter("ym"));
        } catch (Exception e) {
            ym = YearMonth.now();
        }
        List<Map<String, Object>> calDays = new ArrayList<Map<String, Object>>();
        int blanks = ym.atDay(1).getDayOfWeek().getValue() % 7;      // 1일이 무슨 요일인지 (일요일=0)
        for (int i = 0; i < blanks; i++) {
            calDays.add(cell("blank", 0, "", "", ""));               // 앞쪽 빈 칸
        }
        for (int day = 1; day <= ym.lengthOfMonth(); day++) {
            LocalDate date = ym.atDay(day);
            if (date.isAfter(today)) {
                calDays.add(cell("future", day, "future", "", ""));  // 아직 안 온 날
                continue;
            }
            DiaryDTO d = byDate.get(date);
            String todayCss = date.equals(today) ? " today" : "";
            if (d != null) {
                // 일기가 있는 날: 감정 색 점 + 일기 상세로 이동
                calDays.add(cell("entry", day, Mood.cssOf(d.getMood()) + todayCss,
                        "diary?gubun=view&amp;date=" + date,
                        date.getMonthValue() + "월 " + day + "일 " + Mood.labelOf(d.getMood())));
            } else {
                // 일기가 없는 날: 눌러서 그 날짜로 쓰기
                calDays.add(cell("empty", day, "no-entry" + todayCss,
                        "diary?gubun=today&amp;date=" + date,
                        date.getMonthValue() + "월 " + day + "일 기록 없음, 눌러서 쓰기"));
            }
        }
        request.setAttribute("calDays", calDays);
        request.setAttribute("calYmText", ym.getYear() + "년 " + ym.getMonthValue() + "월");
        request.setAttribute("prevYm", ym.minusMonths(1).toString());
        request.setAttribute("nextYm", ym.plusMonths(1).toString());
        request.setAttribute("hasNext", ym.isBefore(YearMonth.now()));

        // ───────── 4. 최근 7일 감정 흐름 그래프 ─────────
        List<double[]> pos = new ArrayList<double[]>();   // 긍정 점수 점들 {x, y}
        List<double[]> neg = new ArrayList<double[]>();   // 부정 점수 점들 {x, y}
        List<String> labels = new ArrayList<String>();
        for (int i = 0; i < 7; i++) {
            LocalDate date = today.minusDays(6 - i);      // 6일 전 ... 오늘
            labels.add(date.format(DateTimeFormatter.ofPattern("MM.dd")));
            DiaryDTO d = byDate.get(date);
            if (d != null && d.isAnalyzed()) {
                double x = i * CHART_W / 6;
                pos.add(new double[] { x, Y_BOTTOM - d.getScore() * Y_PER_POINT });
                neg.add(new double[] { x, Y_BOTTOM - (100 - d.getScore()) * Y_PER_POINT });
            }
        }
        request.setAttribute("chartLabels", labels);
        boolean chartReady = pos.size() >= 2;             // 점이 2개 이상이어야 선을 그릴 수 있음
        request.setAttribute("chartReady", chartReady);
        if (chartReady) {
            request.setAttribute("posLine", smooth(pos));
            request.setAttribute("posArea", area(pos));
            request.setAttribute("negLine", smooth(neg));
            request.setAttribute("negArea", area(neg));
            double[] last = pos.get(pos.size() - 1);
            request.setAttribute("lastX", f(last[0]));
            request.setAttribute("lastY", f(last[1]));
        }

        // 지난주(8~14일 전)와 이번 주(최근 7일)의 평균 점수 차이
        Integer weekDiff = null;
        double nowAvg = average(byDate, today.minusDays(6), today);
        double prevAvg = average(byDate, today.minusDays(13), today.minusDays(7));
        if (nowAvg >= 0 && prevAvg >= 0) {
            weekDiff = (int) Math.round(nowAvg - prevAvg);
        }
        request.setAttribute("weekDiff", weekDiff);       // 비교할 기록이 없으면 null

        // ───────── 5. 최근 일기 4개 (최신이 위) ─────────
        List<DiaryDTO> recent = new ArrayList<DiaryDTO>();
        for (int i = all.size() - 1; i >= 0 && recent.size() < 4; i--) {
            recent.add(all.get(i));
        }
        request.setAttribute("recent", recent);
    }

    // ------------------------------------------------------------------ 도우미

    /** 일기 날짜(java.util.Date) → LocalDate */
    private LocalDate toLocal(DiaryDTO d) {
        return new java.sql.Date(d.getDiaryDate().getTime()).toLocalDate();
    }

    /** 달력 한 칸의 정보 (JSP 에서 ${cell.type}, ${cell.day} 처럼 꺼내 씀) */
    private Map<String, Object> cell(String type, int day, String css, String href, String label) {
        Map<String, Object> m = new HashMap<String, Object>();
        m.put("type", type);
        m.put("day", day);
        m.put("css", css);
        m.put("href", href);
        m.put("label", label);
        return m;
    }

    /** from~to 날짜 사이에 AI 분석이 끝난 일기들의 평균 긍정 점수. 하나도 없으면 -1 */
    private double average(Map<LocalDate, DiaryDTO> byDate, LocalDate from, LocalDate to) {
        int sum = 0;
        int count = 0;
        for (LocalDate date = from; !date.isAfter(to); date = date.plusDays(1)) {
            DiaryDTO d = byDate.get(date);
            if (d != null && d.isAnalyzed()) {
                sum += d.getScore();
                count++;
            }
        }
        return count == 0 ? -1 : (double) sum / count;
    }

    private String moodText(String mood) {
        if ("SUN".equals(mood))   return "마음이 환하게 열린 하루예요.";
        if ("CLOUD".equals(mood)) return "조금 흐린 마음도 괜찮아요.";
        if ("LEAF".equals(mood))  return "고요하고 편안한 하루예요.";
        if ("RAIN".equals(mood))  return "차분히 가라앉은 하루예요.";
        return "";
    }

    private String verdict(int score) {
        if (score >= 70) return "긍정적인 마음이 하루를 채우고 있어요. 오늘은 새로운 가능성을 마주하기 좋은 날이네요.";
        if (score >= 40) return "기쁨과 걱정이 고르게 섞인, 균형을 잡아가는 하루예요.";
        return "조금 무거운 하루였어요. 오늘은 충분히 쉬어가도 괜찮아요.";
    }

    // ------------------------------------------------------------------ 그래프 선 만들기 (SVG path)

    /** 점들을 부드러운 곡선으로 잇는 SVG path 문자열 */
    private String smooth(List<double[]> p) {
        StringBuilder sb = new StringBuilder();
        sb.append("M").append(f(p.get(0)[0])).append(" ").append(f(p.get(0)[1]));
        for (int i = 0; i < p.size() - 1; i++) {
            double[] p0 = i > 0 ? p.get(i - 1) : p.get(i);
            double[] p1 = p.get(i);
            double[] p2 = p.get(i + 1);
            double[] p3 = i + 2 < p.size() ? p.get(i + 2) : p2;
            sb.append(" C").append(f(p1[0] + (p2[0] - p0[0]) / 6)).append(" ").append(f(p1[1] + (p2[1] - p0[1]) / 6))
              .append(" ").append(f(p2[0] - (p3[0] - p1[0]) / 6)).append(" ").append(f(p2[1] - (p3[1] - p1[1]) / 6))
              .append(" ").append(f(p2[0])).append(" ").append(f(p2[1]));
        }
        return sb.toString();
    }

    /** 선 아래를 칠하는 면: 선 + 바닥으로 내려갔다가 시작점으로 돌아오는 닫힌 도형 */
    private String area(List<double[]> p) {
        return smooth(p) + " L" + f(p.get(p.size() - 1)[0]) + " " + Y_BOTTOM + " L" + f(p.get(0)[0]) + " " + Y_BOTTOM + " Z";
    }

    /** 소수 한 자리 문자열 (점(.)으로 고정) */
    private String f(double v) {
        return String.format(Locale.US, "%.1f", v);
    }
}
