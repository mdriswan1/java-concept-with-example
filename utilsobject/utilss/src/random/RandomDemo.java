package random;

import java.security.SecureRandom;
import java.util.Random;

public class RandomDemo {
	public static void main(String[] args) {
		Random random = new Random();
		int num1 = random.nextInt();
		System.out.println(num1);
		int num2 = random.nextInt(100);
		System.out.println(num2);
		int dice = random.nextInt(6) + 1;
		System.out.println(dice);
		double d1 = random.nextDouble();
		System.out.println(d1);
		double d2 = random.nextDouble(500);
		System.out.println(d2);
		boolean b1 = random.nextBoolean();
		System.out.println(b1);
		System.out.println(Integer.MIN_VALUE);

		SecureRandom sr = new SecureRandom();
		int otp = sr.nextInt(100000);
		System.out.println(otp);
		String otpString = String.format("%06d", otp);
		System.out.println("your otp is " + otpString);
		int otp2 = sr.nextInt(900000) + 100000;
		System.out.println("your otp2 is " + otp2);
		int otp3 = sr.nextInt(1, 100000);
		System.out.println(otp3);

		System.out.println("fullname :" + generateFullName());
	}

	public static String generateFullName() {
		String[] firstName = { "arun", "bala", "charan", "divya", "esha" };
		String[] lastNames = { "kumar", "reddt", "sharma", "nair", "patel" };
		Random random = new Random();

		String fullName = firstName[random.nextInt(firstName.length)] + " "
				+ lastNames[random.nextInt(lastNames.length)];
		return fullName;
	}
}
