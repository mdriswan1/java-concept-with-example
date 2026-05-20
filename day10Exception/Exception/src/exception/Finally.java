package exception;
import java.util.*;
public class Finally {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int age=0;
		try {
		age=sc.nextInt();
		}catch (InputMismatchException e) {
			System.out.println("dont enter any other enter integer");
			sc.next();
			age=sc.nextInt();
			System.out.println("catch executed sucessfully");
		}finally {
			System.out.println("your age is "+age);
			sc.close();
		}
		
		
	}
}
