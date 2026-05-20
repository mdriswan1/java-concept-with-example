package assesment2.task1;

import java.io.Serializable;

public class User implements Validator ,Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 5974332035530415606L;
	private String email;
	private String password;
	
	public User(String email,String password) throws InvalidEmailException, WeakPasswordException {
		if(emailValidater(email)) {
			if(passwordValidater(password)) {
				this.email=email;
				this.password=password;
			}else {
				throw new WeakPasswordException("password must should be more than 8 character  ");
			}
		}else {
			throw new  InvalidEmailException("invalid email ");
		}
		
	}

	@Override
	public boolean emailValidater(String email) {
		if(email.contains("@")&& email.contains(".")) {
			return true;
		}
		return false;
	}

	@Override
	public boolean passwordValidater(String password) {
		if(password.length()>8){
			return true;
		}
		return false;
	}

	@Override
	public String toString() {
		return "User [email=" + email + ", password=" + password + "]";
	}
	
}
