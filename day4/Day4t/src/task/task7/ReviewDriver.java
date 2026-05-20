package task.task7;
import java.util.*;
public class ReviewDriver {
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("enter the rating");
		int rating=sc.nextInt();
		if(rating>=0 && rating <=5) {
			Review r1=new Review(1,rating, "not good", "ussain");
			System.out.println(r1);
		}else {
			System.out.println("rating not valid");
		}
	}
}
