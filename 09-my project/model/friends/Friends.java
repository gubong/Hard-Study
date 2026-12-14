package command.friends;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import common.CommonExecute;
import controller.friends;
import dao.FriendDTO;
import dao.FriendsDao;
import dto.DiaryDTO;
import dto.ProDto;

public class Friends implements CommonExecute {

	@Override
	public void execute(HttpServletRequest request) {
		HttpSession session = request.getSession();
		ProDto proDto = (ProDto)session.getAttribute("loginUser");
		String myCode = proDto.getFriendCode();
		
		FriendsDao dao = new FriendsDao();
		
		ArrayList<FriendDTO> friends = dao.getFriendList(myCode);        // 이름, 친구된 날짜
		
		ArrayList<FriendDTO> infos   = dao.getFriendOpenInfo(myCode);    // 공개 일기 수, 마지막 날짜

		for (FriendDTO f : friends) {                    // 친구 한 명씩
		    for (FriendDTO info : infos) {               // 정보 목록에서 같은 코드를 찾기
		        if (f.getFriendCode().equals(info.getFriendCode())) {
		            f.setOpenCnt(info.getOpenCnt());
		            f.setLastDate(info.getLastDate());
		            break;                               // 찾았으니 안쪽 반복 끝
		        }
		    }
		}
		request.setAttribute("friends", friends);        // 화면에서 반복해서 보여줄 목록
		request.setAttribute("myFriendCode", myCode);    // 화면 위에 보여줄 내 친구코드
		request.setAttribute("myCode", myCode);
	}

}
