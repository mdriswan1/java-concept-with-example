package random;

import java.security.SecureRandom;
import java.util.Random;

public class Predictability {
	public static void main(String[] args) {
		Random r1 = new Random(1000);
		Random r2 = new Random(1000);
		System.out.println(r1.nextInt());
		System.out.println(r2.nextInt());

		SecureRandom sr1 = new SecureRandom();
		SecureRandom sr2 = new SecureRandom();
		System.out.println(sr1.nextInt());
		System.out.println(sr2.nextInt());
	}
}
