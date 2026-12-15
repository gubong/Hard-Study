package command.pro;

import java.security.NoSuchAlgorithmException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.websocket.Session;

import common.CommonExecute;
import common.CommonUtil;
import dao.ProDao;
import dto.ProDto;

public class proLogin implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		ProDao dao = ProDao.getDao();
		String memberId = request.getParameter("userId");
		String pw = request.getParameter("userPw");
		
		try {
			pw = dao.encryptSHA2561(pw);
		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		ProDto dto = dao.getLogin(memberId,pw);
		String msg="",url="",gubun="";
		
		if(dto==null) {
			msg="아이디나 비밀번호가 정확하지 않습니다.";
			url="pro";
			gubun="Login";
		}
		else {
			msg=dto.getName()+"님 환영합니다";
			url="pro";
			gubun="index";
			HttpSession session = request.getSession();
			String day = CommonUtil.getToday();
			session.setAttribute("day", day);
			session.setAttribute("sessionId", memberId);
			session.setAttribute("sessionName", dto.getName());
			session.setAttribute("loginUser", dto);
			session.setMaxInactiveInterval(60*60*4);
			if(memberId.equals("manager")) {
				session.setAttribute("sessionLevel", "top");
			}
		}
		
		request.setAttribute("msg", msg);
		request.setAttribute("url", url);
		request.setAttribute("gubun", gubun);
		
	}

}
