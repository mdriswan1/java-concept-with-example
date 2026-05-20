package day3task;
import java.util.*;
public class Electriccity {
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("enter the unit");
		float unit=sc.nextFloat();
		float bill=0;
		
		if(unit>0 && unit<=100) {
			bill=unit*5;
		}
		else if(unit>100 && unit<=200) {
			float rem=unit-100;
			System.out.println(rem);
			float rem2=unit-rem;
			System.out.println(rem2);
			bill+=rem*8;
			
			bill+=rem2*5;
			System.out.println(bill);
			
			
			
		}
		else if(unit>200) {
			float rem=100*5;
			float rem2=100*8;
			float rem3=(unit-200)*10;
			bill=rem+rem2+rem3;
			System.out.println(bill);
		}
		
	}
}
