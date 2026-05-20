package day3task;
import java.util.*;
public class Stringgg {
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("enter the sentence");
		String input=sc.nextLine();
		if(input!=null) {
			System.out.println("length of the input is :"+input.length());
			System.out.println("number of words in the String "+input.split(" ").length);
			if(input.contains("java")) {
				System.out.println("yes is contain java");
			}
			System.out.println("upper case"+input.toUpperCase());
			System.out.println("lower case"+input.toLowerCase());
			
		}
		
	}
}
