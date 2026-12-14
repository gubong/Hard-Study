package command.friends;

import javax.servlet.http.HttpServletRequest;

import common.CommonExecute;
import common.CommonUtil;
import controller.friends;
import dao.FriendsDao;

public class FriendsAdd implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		FriendsDao dao = new FriendsDao();
		String myCode = request.getParameter("myCode");
		String friendCode = request.getParameter("friendCode");
		String reg_date = CommonUtil.getToday();
		int result = dao.friendAdd(myCode,friendCode,reg_date);
		String msg,url,apple;
		if(result != 0) {
			msg = "친구등록 완료";
			url = "friends";
			apple = "friends";
		}else {
			msg = "이미 추가된 친구입니다.";
			url = "friends";
			apple = "friends";
		}
		request.setAttribute("apple", apple);
		request.setAttribute("msg", msg);
		request.setAttribute("url", url);
	}

}
