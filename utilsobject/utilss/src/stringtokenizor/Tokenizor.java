package stringtokenizor;

import java.util.StringTokenizer;

public class Tokenizor {
	public static void main(String[] args) {
		String str="this is a test value";
		String str2="Rajesh,Arun,,divya,varun";
		StringTokenizer stk1=new StringTokenizer(str);
		while(stk1.hasMoreTokens()) {
			System.out.println(stk1.nextToken());
		}
		System.out.println("\n");
		StringTokenizer stk2=new StringTokenizer(str2,",");
		
		while(stk2.hasMoreTokens()) {
			System.out.println(stk2.nextToken());
		}
		System.out.println("\n");
		String[] sparr=str2.split(",");
		for(String s:sparr) {
			System.out.println(s);
		}
	}
}
