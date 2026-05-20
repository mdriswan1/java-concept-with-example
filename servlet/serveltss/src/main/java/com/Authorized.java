package com;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.websocket.Session;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Servlet implementation class Authorized
 */
@WebServlet("/authorized")
public class Authorized extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public Authorized() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		System.out.println("inside authorize");
		HttpSession session=request.getSession();
		session.setAttribute("session", session.getId());
		InputStream is = getServletContext().getResourceAsStream("/WEB-INF/config.properties");
		Properties prop=new Properties();
		prop.load(is);
		
		String roles=prop.getProperty("roles");
		String [] roleArray=roles.split(",");
		request.getSession().setAttribute("role", roleArray[0]);
		System.out.println("before dispath");
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("/routing");
		dispatcher.forward(request, response);
		System.out.println("after dispath");
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
		doGet(request,response);
		
	}

}
