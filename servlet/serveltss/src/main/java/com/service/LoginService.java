package com.service;

import java.sql.SQLException;

import com.db.Login;
import org.mindrot.jbcrypt.BCrypt;

public class LoginService {
	public static boolean validate(String username,String password) throws ClassNotFoundException, SQLException {
		String dbpass= Login.checkLogin(username);
		if(dbpass!=null) {
			return BCrypt.checkpw(password,dbpass);
		}
		return false;
		
		
		
	}
}
