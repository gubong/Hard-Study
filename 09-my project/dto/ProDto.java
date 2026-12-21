package dto;

public class ProDto {
	public String memberId, friendCode, name, pw, pw_len, email_1, email_2, joinDate, updateDate, deleteDate;

	
	public ProDto(String memberId, String friendCode, String name, String pw, String pw_len, String email_1,
			String email_2, String joinDate, String updateDate, String deleteDate) {
		this.memberId = memberId;
		this.friendCode = friendCode;
		this.name = name;
		this.pw = pw;
		this.pw_len = pw_len;
		this.email_1 = email_1;
		this.email_2 = email_2;
		this.joinDate = joinDate;
		this.updateDate = updateDate;
		this.deleteDate = deleteDate;
	}

	public ProDto() {
		// TODO Auto-generated constructor stub
	}

	
	

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public void setFriendCode(String friendCode) {
		this.friendCode = friendCode;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setPw(String pw) {
		this.pw = pw;
	}

	public void setPw_len(String pw_len) {
		this.pw_len = pw_len;
	}

	public void setEmail_1(String email_1) {
		this.email_1 = email_1;
	}

	public void setEmail_2(String email_2) {
		this.email_2 = email_2;
	}

	public void setJoinDate(String joinDate) {
		this.joinDate = joinDate;
	}

	public void setUpdateDate(String updateDate) {
		this.updateDate = updateDate;
	}

	public void setDeleteDate(String deleteDate) {
		this.deleteDate = deleteDate;
	}

	public String getMemberId() {
		return memberId;
	}

	public String getFriendCode() {
		return friendCode;
	}

	public String getName() {
		return name;
	}

	public String getPw() {
		return pw;
	}

	public String getPw_len() {
		return pw_len;
	}

	public String getEmail_1() {
		return email_1;
	}

	public String getEmail_2() {
		return email_2;
	}

	public String getJoinDate() {
		return joinDate;
	}

	public String getUpdateDate() {
		return updateDate;
	}

	public String getDeleteDate() {
		return deleteDate;
	}



}

