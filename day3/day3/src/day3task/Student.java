package day3task;
import java.util.*;
public class Student {
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("enter the mark");
		float mark=sc.nextFloat();
		
		if(mark>=90&&mark<=100) {
			System.out.println("A+");
		}else if(mark>=80&&mark<90) {
			System.out.println("b+");
		}else if(mark>=70 && mark<80) {
			System.out.println("C+");
		}else if(mark>=60 && mark<70) {
			System.out.println("d+");
		}else if(mark>=50 && mark<60) {
			System.out.println("E+");
		}else if(mark>=40 && mark<50) {
			System.out.println("F+");
		}else {
			System.out.println("invalid mark");
		}
	}
}
