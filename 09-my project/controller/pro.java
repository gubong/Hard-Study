package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import command.pro.MainIndex;
import command.pro.ProLogout;
import command.pro.ProSave;
import command.pro.proLogin;
import common.CommonExecute;
import common.CommonUtil;

/**
 * Servlet implementation class pro
 */
@WebServlet("/pro")
public class pro extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public pro() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String gubun = request.getParameter("gubun");
		if(gubun==null||gubun.equals("")) gubun="fake";
		String viewPage = "";
		if(gubun.equals("fake")) {
			viewPage = "index.html";
		}else if(gubun.equals("index")) {
			CommonExecute pro = new MainIndex();
			pro.execute(request);
			viewPage = "pro/index.jsp";
		}else if(gubun.equals("Login")) {
			viewPage = "pro/login.jsp";
		}else if(gubun.equals("login.do")){
			CommonExecute pro = new proLogin();
			pro.execute(request);
			viewPage = "common_alert.jsp";
		}else if(gubun.equals("logout")) {
			CommonExecute pro = new ProLogout();
			pro.execute(request);
			viewPage = "common_alert.jsp";
		}else if(gubun.equals("save")) {
			CommonExecute pro = new ProSave();
			pro.execute(request);
			viewPage = "common_alert.jsp";
		}else if(gubun.equals("join")) {
			viewPage = "pro/join.jsp";
		}else if(gubun.equals("friends")) {
			viewPage = "friends";
		}else if(gubun.equals("report")) {
			viewPage = "report";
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
