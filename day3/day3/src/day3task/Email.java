package day3task;
import java.util.*;
public class Email {
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		String email=sc.next();
		if(email.contains("@")&&(email.charAt(0)>=97) &&(email.charAt(email.length()-1)<=122&& (email.charAt(email.length()-1)>=97))) {
			System.out.println("email is valid");
		}
		else {
			System.out.println("invalid mail");
		}
	}
}
