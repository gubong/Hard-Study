package dto;

/** 기분 코드 (DB에는 SUN / CLOUD / LEAF / RAIN 으로 저장) */
public enum Mood {
    SUN("맑음", "m-sun"),
    CLOUD("흐림", "m-cloud"),
    LEAF("평온", "m-leaf"),
    RAIN("차분", "m-rain");

    private final String label;   // 화면에 보여줄 이름
    private final String css;     // style.css 의 색 클래스

    Mood(String label, String css) { this.label = label; this.css = css; }

    public String getLabel() { return label; }
    public String getCss() { return css; }

    /** DB 코드("SUN") → Mood. 모르는 값이면 null */
    public static Mood of(String code) {
        for (Mood m : values()) if (m.name().equals(code)) return m;
        return null;
    }

    public static String labelOf(String code) { Mood m = of(code); return m == null ? "" : m.label; }
    public static String cssOf(String code)   { Mood m = of(code); return m == null ? "" : m.css; }
}
