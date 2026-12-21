package dto;

import java.util.Date;

/** 일기 테이블 (diary) */
public class DiaryDTO {
	private Integer No;
    private String friendCode;      // 작성자의 친구코드
    private Date diaryDate;         // 일기날짜
    private String title;           // 일기제목
    private String content;         // 일기내용
    private String mood;            // 기분 코드 (SUN / CLOUD / LEAF / RAIN)
    private Integer score;          // 감정점수 = 긍정 % (AI 분석 전에는 null)
    private String comfort;         // 위로글 (AI 분석 전에는 null)
    private Date updateDate;        // 수정날짜
    private String openYn;          // 공개비공개 (Y / N)
    private String writerName;       // 작성자 이름 (member JOIN 으로 채움)
    private int rn;
    
    
    
    public int getRn() {
		return rn;
	}
	public void setRn(int rn) {
		this.rn = rn;
	}
	public Integer getNo() {
		return No;
	}
	public void setNo(Integer no) {
		No = no;
	}
	
	public String getFriendCode() { return friendCode; }
    public void setFriendCode(String friendCode) { this.friendCode = friendCode; }

    public Date getDiaryDate() { return diaryDate; }
    public void setDiaryDate(Date diaryDate) { this.diaryDate = diaryDate; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getMood() { return mood; }
    public void setMood(String mood) { this.mood = mood; }

    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }

    public String getComfort() { return comfort; }
    public void setComfort(String comfort) { this.comfort = comfort; }

    public Date getUpdateDate() { return updateDate; }
    public void setUpdateDate(Date updateDate) { this.updateDate = updateDate; }

    public String getOpenYn() { return openYn; }
    public void setOpenYn(String openYn) { this.openYn = openYn; }

    public String getWriterName() { return writerName; }
    public void setWriterName(String writerName) { this.writerName = writerName; }

    public String getMoodName() { return Mood.labelOf(mood); }   // 맑음
    public String getMoodCss()  { return Mood.cssOf(mood); }     // m-sun

    /** 친구에게 공개 중인지 */
    public boolean isOpen() { return "Y".equals(openYn); }

    /** AI 분석이 끝났는지 */
    public boolean isAnalyzed() { return score != null; }

    /** 부정 % = 100 - 긍정 % (분석 전이면 null) */
    public Integer getNegScore() { return score == null ? null : 100 - score; }

    @Override
    public String toString() {
        return "DiaryDTO [" + "friendCode=" + friendCode + ", diaryDate=" + diaryDate + ", title=" + title + ", mood=" + mood + ", score=" + score + ", comfort=" + comfort + ", updateDate=" + updateDate + ", openYn=" + openYn + "]";
    }
}
