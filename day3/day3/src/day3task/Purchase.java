package day3task;
import java.util.*;
public class Purchase {
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("enter the amount");
		float amount=sc.nextFloat();
		float bill=0;
		if(amount>=5000) {
			bill=amount-(amount*10/100);
			System.out.println("total bill :" +bill);
		}else if(amount>=3000) {
			bill=amount-(amount*5/100);
			System.out.println("total bill "+bill);
		}else {
			bill=amount;
			System.out.println("totl bill "+bill);
		}
	}
}
