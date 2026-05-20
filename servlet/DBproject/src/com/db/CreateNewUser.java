package com.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

public class CreateNewUser {
	public boolean registerUser(String username,String password,String full_name) {
		StringBuilder sql=new StringBuilder();
		  
		sql.append("insert into users (username, password, full_name, is_active, create_at) ");
		sql.append("values (?, ?, ?, ?, ?)");
		boolean flag=false;
		 try {
			Class.forName("org.postgresql.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try(Connection conn=CreateConnection.getConnection();
				PreparedStatement ps=conn.prepareStatement(sql.toString());){
			ps.setString(1, username);
			ps.setString(2, password);
			ps.setString(3, full_name);
			ps.setBoolean(4,true);
			ps.setTimestamp(5, new Timestamp(System.currentTimeMillis()));
			int rowinserted=ps.executeUpdate();
			if(rowinserted>0) {
				flag=true;
			}
			
			
		}catch (SQLException e) {
			e.printStackTrace();
			flag=false;
			// TODO: handle exception
		}
		
	return flag;
	
	}
}
