package exception;
import java.util.*;
public class InputMismatchDemo {
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("enter the input as a integer");
		int age=0;
		try {
		age=sc.nextInt();
		}catch (InputMismatchException e) {
			System.out.println("dont enter any other enter integer");
			sc.next();
			age=sc.nextInt();
		}
		System.out.println("your age is "+age);
		sc.close();
	}
}
