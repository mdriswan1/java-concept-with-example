package day3task;
import java.util.*;
public class Movie {
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("enter how many tickets ");
		int count=sc.nextInt();
		double total_price=0;
		double per_ticket=200;
		if(count>=5) {
			double ticket_price=count*per_ticket;
			total_price=ticket_price-(ticket_price*20/100);
			System.out.println(String.format("total price with discount is %.2f", total_price));
		}else if(count>=2 && count<=4) {
			double ticket_price=count*per_ticket;
			total_price=ticket_price-(ticket_price*10/100);
			System.out.println(String.format("total price with discount is %.2f", total_price));
		}else if(count==1){
			double ticket_price=count*per_ticket;
			total_price=ticket_price;
			System.out.println(String.format("total price with discount is %.2f", total_price));
		}else {
			System.out.println("invalid count");
		}
	}
}
