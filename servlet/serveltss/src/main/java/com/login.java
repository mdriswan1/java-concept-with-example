package com;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.jsp.tagext.TryCatchFinally;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputFilter.Config;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import com.service.LoginService;

/**
 * Servlet implementation class login
 */
//@WebServlet("/login")

@WebServlet( initParams = { @WebInitParam(name = "maxAt", value = "3") },urlPatterns = { "/login" })
public class login extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private int maxAt;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public login() {
		super();
		// TODO Auto-generated constructor stub
	}

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		String attempts = config.getInitParameter("maxAt");
		maxAt = Integer.parseInt(attempts);
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		

		
			
			String username = request.getParameter("username");
			String password = request.getParameter("password");
			PrintWriter out = response.getWriter();
			ServletContext context = request.getServletContext();

			HttpSession session = request.getSession();
			session.setMaxInactiveInterval(1);

			InputStream is = getServletContext().getResourceAsStream("/WEB-INF/config.properties");
			Properties prop = new Properties();

			prop.load(is);
			System.out.println(prop.getProperty("appname"));
			System.out.println(prop.getProperty("version"));
			System.out.println(prop.getProperty("supportemail"));

			System.out.println(context.getRealPath("/WEB-INF/config.properties"));
			System.out.println(Integer.parseInt(getServletConfig().getInitParameter("maxAt")));
			Integer count = (Integer) session.getAttribute("numAt");
			if (count == null) {
				count = 0;
			}

			try {
				if (LoginService.validate(username, password)) {

					if (count >= 3) {
						
						RequestDispatcher dispatcher = request.getRequestDispatcher("login.jsp");

						dispatcher.include(request, response);
						out.print("you reached max attempt");
					} else {
							
						Map<String, String> userin=(Map<String, String>) getServletContext().getAttribute("userin");
						
						if(userin==null) {
							 userin=new HashMap<String, String>();
							getServletContext().setAttribute("userin", userin);
						}
						

						out.print("login successfully");
						userin.put("username", username);

						session.setAttribute("username", username);
						
						session.setAttribute("numAt", 0);
						
//					userin.put(username, request.getSession().getId());
//					request.getServletContext().setAttribute("userin", userin);

						
						RequestDispatcher dispatcher = request.getRequestDispatcher("/authorized");
						dispatcher.forward(request, response);
						System.out.println("after dispatcher");

					}

				}

				else {
					count++;

					session.setAttribute("numAt", count);

				}
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (ServletException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if (count > 3) {
				
				RequestDispatcher dispatcher = request.getRequestDispatcher("login.jsp");

				dispatcher.include(request, response);
				out.print("you reached max attempt");
			} else {
				
				RequestDispatcher dispatcher = request.getRequestDispatcher("login.jsp");

				dispatcher.include(request, response);
				out.print("invalid username or password  no of attempt :" + count);
			}

		

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

}
