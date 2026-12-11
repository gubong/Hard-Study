package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import command.diary.DiaryDiary;
import command.diary.DiarySave;
import command.diary.DiaryView;
import command.pro.ProLogout;
import command.pro.ProSave;
import command.pro.proLogin;
import common.CommonExecute;
import common.CommonUtil;

/**
 * Servlet implementation class diary
 */
@WebServlet("/diary")
public class diary extends HttpServlet {
	private static final long serialVersionUID = 1L;
 //권구봉 짱짱      
    /**
     * @see HttpServlet#HttpServlet()
     */
    public diary() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String gubun = request.getParameter("gubun");
		if(gubun==null||gubun.equals("")) gubun="today";
		String viewPage = "";
		if(gubun.equals("today")) {
			request.setAttribute("apple", "today");
			viewPage = "diary/today.jsp";	
			
		}else if(gubun.equals("save")) {
			CommonExecute diary = new DiarySave();
			diary.execute(request);
			viewPage = "common_alert.jsp";	
			
		}else if(gubun.equals("view")) {
			CommonExecute diary = new DiaryView();
			diary.execute(request);
			request.setAttribute("apple", "view");
			viewPage = "diary/diary-view.jsp";
			
		}else if(gubun.equals("diary")) {
			CommonExecute diary = new DiaryDiary();
			diary.execute(request);
			request.setAttribute("apple", "diary");
			viewPage = "diary/diary.jsp";
			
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
