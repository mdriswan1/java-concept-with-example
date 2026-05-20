package com.service;

import org.mindrot.jbcrypt.BCrypt;



import com.db.CreateNewUser;

public class SignupService {
	public boolean signup(String username,String password,String fullname) {
		password=BCrypt.hashpw(password, BCrypt.gensalt(10));
		CreateNewUser cn=new CreateNewUser();
		
		return cn.registerUser(username, password, fullname);
		
	}
}
