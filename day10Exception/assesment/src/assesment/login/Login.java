package assesment.login;
import java.util.*;
public class Login {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try {
			System.out.print("enter the username :");
			String userName=sc.next();
			System.out.print("enter the password :");
			String password=sc.next();
			if(userName.isEmpty() ) {
				throw new InvalidUserNameException("user cannot be empty");
			}
			if(password.length()<8){
				throw new InvalidPasswordException("weak password");
			}
			System.out.println("login successfully");
		}catch (InvalidUserNameException e) {
			System.out.println(e.getMessage());
		}catch (InvalidPasswordException e) {
			System.out.println(e.getMessage());
		}
	}
}
