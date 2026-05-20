package com.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Login {
	public static String checkLogin(String username) throws ClassNotFoundException, SQLException {
		String sql = "select password from users where username =?";
		Class.forName("org.postgresql.Driver");

		try (Connection con = CreateConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, username);

			ResultSet rs = ps.executeQuery();
			boolean falg = rs.next();
			if (falg) {
				return rs.getString("password");
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
		return null;
	}
}
