package functionalprog.basic;

import java.util.function.Predicate;

public class AgeCheck {
	public static void main(String[] args) {
		Predicate<Integer> checkAge=(age)->age>18;

	
		
		boolean b1=checkAge.test(14);
		boolean b2=checkAge.test(23);
		System.out.println(b1+"\n"+b2);
	}
}
