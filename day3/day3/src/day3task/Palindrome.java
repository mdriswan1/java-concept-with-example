package day3task;
import java.util.*;
public class Palindrome {
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		String s1="malayalam";
		String s3="";
		StringBuilder s2=new StringBuilder();
		for(int i=s1.length()-1;i>=0;i--) {
			s2.append(s1.charAt(i));
			s3+=s1.charAt(i);
		}
		
		if(s1.equals(s3))
			System.out.println("palindrome");
		else
			System.out.println("not a palindrome");
		
		System.out.println(s1);
		System.out.println(s2);
	}
}
