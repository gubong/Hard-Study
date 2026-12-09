package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import command.friends.Friends;
import command.friends.FriendsAdd;
import command.pro.ProLogout;
import command.pro.ProSave;
import command.pro.proLogin;
import common.CommonExecute;

/**
 * Servlet implementation class friends
 */
@WebServlet("/friends")
public class friends extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public friends() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String gubun = request.getParameter("gubun");
		if(gubun==null||gubun.equals("")) gubun="list";
		String viewPage = "";	
		if(gubun.equals("list")) {
			CommonExecute friends = new Friends();
			friends.execute(request);
			viewPage = "diary/friends.jsp";
		
		}else if(gubun.equals("add")) {
			CommonExecute friends = new FriendsAdd();
			friends.execute(request);
			viewPage = "common_alert.jsp";
		}
		
		
		RequestDispatcher rd = request.getRequestDispatcher(viewPage);
		rd.forward(request, response);
			
	
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
