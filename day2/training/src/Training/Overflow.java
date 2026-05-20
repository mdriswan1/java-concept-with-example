package Training;

import java.math.BigDecimal;

public class Overflow {
	public static void main(String[] args) {
		String s1="Welcome to java programming";
		System.out.println(s1.replace('W', 'w'));
		System.out.println(s1);
		String s2=s1.replace('W', 'w');
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println(s1.codePointAt(12));
		System.out.println(s1.contains("java"));
		System.out.println(s1.startsWith("wel"));
		System.out.println(s1.endsWith("ing"));
		System.out.println(s1.equals(s2));
		System.out.println(s1.equalsIgnoreCase(s2));
		System.out.println(s1.isEmpty());
		String s3=" ";
		String s4="";
		System.out.println(s3.isBlank());
		System.out.println(s3.isEmpty());
		System.out.println(s4.isBlank());
		System.out.println(s4.isEmpty());
		System.out.println(s1.codePointAt(3));
		
	}
}
