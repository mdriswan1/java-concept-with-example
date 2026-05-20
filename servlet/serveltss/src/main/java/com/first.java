package com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class first
 */
@WebServlet(urlPatterns = {"/first","/second"})
public class first extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public first() {
        // TODO Auto-generated constructor stub
    }
    
    public void init() {
    	System.out.println("inside the init method");
    }
    
    public void destroy() {
    	System.out.println("inside the destroy method");
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		PrintWriter out=response.getWriter();
		
		String urlPattern=request.getServletPath();
		System.out.println("url pattern : "+urlPattern);
		if(urlPattern.equals("/first")) {
			out.print("welcome 1 to servlet");
		}else {
			out.print("welcome 2 to servet");
		}
		
		
		
	
	}

	
	 

}
