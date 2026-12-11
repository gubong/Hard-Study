package command.diary;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;
import dao.DiaryDAO;
import dto.DiaryDTO;
import dto.ProDto;

public class DiaryView implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		ProDto dto = (ProDto)session.getAttribute("loginUser");
		String friendcode = dto.getFriendCode();
		
		String newCode = request.getParameter("friendCode");
		if(newCode != null) friendcode = newCode;
		String date = request.getParameter("date");
		DiaryDAO dao = new DiaryDAO();
		DiaryDTO dto2 = dao.getView(friendcode, date);
		request.setAttribute("dto", dto2);
		
	}

}
