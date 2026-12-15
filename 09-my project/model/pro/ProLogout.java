package command.pro;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.websocket.Session;

import common.CommonExecute;
import dao.ProDao;

public class ProLogout implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		ProDao dao = ProDao.getDao();
		HttpSession session = request.getSession();
		String name = (String)session.getAttribute("sessionName");
		session.invalidate();
		request.setAttribute("msg", name+"님 로그아웃 되었습니다.");
		request.setAttribute("url", "pro");
		request.setAttribute("gubun", "");
	}

}
