package exception.custom;

public class UserRegisteration {
	public void registeruser(String name,String email) 
		throws InvalidException{
			if(email==null || !email.contains("@")|| !email.contains(".")) {
				throw new InvalidException("invalid email "+email);
			}
			System.out.println("user registerSuccessfully "+email);
		}
	
}
