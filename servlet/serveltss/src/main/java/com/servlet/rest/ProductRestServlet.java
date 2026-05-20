package com.servlet.rest;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import com.util.ProductManager;

/**
 * Servlet implementation class ProductRestServlet
 */
@WebServlet("/api/product/*")
public class ProductRestServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	ProductManager manager = null;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ProductRestServlet() {

		super();
		manager = new ProductManager();
		manager.initialize();

		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		PrintWriter out = response.getWriter();
		response.setContentType("application/json");

		String path = request.getPathInfo();

		if (path == null || path.equals("")) {
			System.out.println("inside if");

			String json = manager.getAllProducts();
			
			out.print(json);

		} else {
			System.out.println("inside else");
			String[] checking = path.split("/");
			
			
			if (checking[1].equals("id")) {
				System.out.println("inside 2 if");

				String id = checking[2];
				String singleProduct = manager.getProductDetails(id);
				out.print(singleProduct);
			} else if (checking[1].equals("category")) {
				System.out.println("inside 2 else");
				String category = checking[2];
				String json = manager.getProductByCategory(category);
				out.print(json);
			}
		}

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		String productid=request.getParameter("id");
		String productname=request.getParameter("name");
		String category=request.getParameter("category");
		double price=Double.parseDouble(request.getParameter("price"));
		boolean isavailable=Boolean.valueOf(request.getParameter("available"));
		manager.addNewProduct(productid, productname, category, price, isavailable);
		response.setContentType("application/json");
		response.getWriter().print("{\"message\":\"product created\"}");

	}

}
