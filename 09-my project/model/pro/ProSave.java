package command.pro;

import javax.servlet.http.HttpServletRequest;

import java.security.NoSuchAlgorithmException;
import java.util.*;
import common.CommonExecute;
import dao.ProDao;
import dto.ProDto;

public class ProSave implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		ProDao dao = ProDao.getDao();
		
		String memberId = request.getParameter("userId");
		String name = request.getParameter("userName");
		String pw = request.getParameter("userPw");
		String pw_len = Integer.toString(pw.length());
		String email_1 = request.getParameter("email1");
		String email_2 = request.getParameter("email2");	
		String joinDate = common.CommonUtil.getToday();
		try {
			pw = dao.encryptSHA2561(pw);
		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String friendCode = dao.createFriendCode();
		ProDto dto = new ProDto(memberId, friendCode, name, pw, pw_len, email_1, email_2, joinDate, "", "");
		int result = dao.getSave(dto);
		
		String msg = result==1? "회원가입완료":"회원가입오류";
		String gubun = result==1? "Login" : "join";
		request.setAttribute("msg", msg);
		request.setAttribute("url", "pro");
		request.setAttribute("gubun", gubun);
	}

}
