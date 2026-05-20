package com.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import com.google.gson.Gson;

public class ProductManager {
	List<Product> productList=null;
	
	
	
	public  void initialize() {
		System.out.println("inside initialize method");
		productList =new ArrayList<Product>();
		
		productList.add(new Product("p1","iphone 16 pro","mobile phone" , 115000, true));
		productList.add(new Product("p2","sony bravia","TV" , 650000, true));
		productList.add(new Product("p3","samsing z20","mobile phone" , 87000, false));
		productList.add(new Product("p4","dell xps","laptop" , 43000, true));
		productList.add(new Product("p5","lenova l30","laptop" , 50000, false));
		productList.add(new Product("p6","bluetooth","accessories" , 450, true));
		
	}
	public String getAllProducts() {
//		initialize();
//		StringBuilder sb=new StringBuilder("[");
//		System.out.println(productList);
//		for(Product p:productList) {
//			sb.append("{");
//			sb.append("\"id\":\"").append(p.getId()).append("\",");
//			sb.append("\"name\":\"").append(p.getName()).append("\",");
//			sb.append("\"category\":\"").append(p.getCategory()).append("\",");
//			sb.append("\"price\":\"").append(p.getPrice()).append("\",");
//			sb.append("\"availability\":\"").append(p.isAvailable()).append("\"");
//			sb.append("}");
//			sb.append(",");
//		}
//		if(sb.length()>1) {
//			System.out.println("inside if sb");
//			sb.deleteCharAt(sb.length()-1);
//		}
//		System.out.println(sb);
//		sb.append("]");
//		
		
//		return sb.toString() ;
		Context ctx;
		List<Product> products=new ArrayList<Product>();
		try {
			ctx=new InitialContext();
			DataSource ds=(DataSource) ctx.lookup("java:comp/env/jdbc/vastprodb");
			Connection conn=ds.getConnection();
			PreparedStatement ps=conn.prepareStatement("SELECT * FROM product");
			ResultSet rs=ps.executeQuery();
			
			
			while(rs.next()) {
				String id=rs.getString("product_id");
				String name=rs.getString("p_name");
				String category=rs.getString("category");
				double price=rs.getDouble("price");
				boolean isavailable=rs.getBoolean("is_available");
				
				
				Product p=new Product(id, name, category, price, isavailable);
				products.add(p);
			}
		}catch (NamingException|SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		
		
		
		
		
		Gson gson=new Gson();
		String json=gson.toJson(products);
		System.out.println(json);
		return json;
		
	}
	
	public String  getProductDetails(String id) {
		System.out.println("inside get product method");
		Context ctx;
		Product p = null;
		try {
			ctx=new InitialContext();
			DataSource ds=(DataSource) ctx.lookup("java:comp/env/jdbc/vastprodb");
			Connection conn=ds.getConnection();
			PreparedStatement ps=conn.prepareStatement("SELECT * FROM product where product_id=?");
			ps.setInt(1, Integer.parseInt(id));
			ResultSet rs=ps.executeQuery();
			
			
			while(rs.next()) {
				
				String id1=rs.getString("product_id");
				String name=rs.getString("p_name");
				String category=rs.getString("category");
				double price=rs.getDouble("price");
				boolean isavailable=rs.getBoolean("is_available");
				
				
				 p=new Product(id1, name, category, price, isavailable);
				
			}
		}catch (NamingException|SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		
		Gson gson=new Gson();
		
		
		String json =gson.toJson(p);
		System.out.println(json);
		return json;
	}
	
	
	public   void addNewProduct(String productid,String name,String category,double price,boolean  isavailable) {
		Product p=new Product(productid, name, category, price, isavailable);
		productList.add(p);
		Context ctx;
		
		try {
			ctx=new InitialContext();
			DataSource ds=(DataSource) ctx.lookup("java:comp/env/jdbc/vastprodb");
			Connection conn=ds.getConnection();
			PreparedStatement ps=conn.prepareStatement("insert into product(p_name,category,price) values(?,?,?);");
			ps.setString(1, name);
			ps.setString(2, category);
			ps.setDouble(3, price);
			ps.executeUpdate();
			
			
			
			
		}catch (NamingException|SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		
	}
	
	
	
	
	public String  getProductByCategory(String category) {
		Context ctx;
		List<Product> products=new ArrayList<Product>();
		try {
			ctx=new InitialContext();
			DataSource ds=(DataSource) ctx.lookup("java:comp/env/jdbc/vastprodb");
			Connection conn=ds.getConnection();
			PreparedStatement ps=conn.prepareStatement("SELECT * FROM product where category like ?");
			ps.setString(1,"%"+category+"%");
			ResultSet rs=ps.executeQuery();
			
			
			while(rs.next()) {
				String id=rs.getString("product_id");
				String name=rs.getString("p_name");
				String category1=rs.getString("category");
				double price=rs.getDouble("price");
				boolean isavailable=rs.getBoolean("is_available");
				
				
				Product p=new Product(id, name, category1, price, isavailable);
				products.add(p);
			}
		}catch (NamingException|SQLException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		
		
		
		
		
		Gson gson=new Gson();
		String json=gson.toJson(products);
		System.out.println(json);
		return json;
		
		
		
	}
}
