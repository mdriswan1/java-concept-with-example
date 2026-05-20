package taskday2;
import java.util.Scanner;
public class product {
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		String[] productName=new String[7];
		double totalPrice=0;
		double [] price=new double[7];
		for(int i=0;i<price.length;i++) {
			productName[i]=sc.next();
			price[i]=sc.nextDouble();
			totalPrice+=price[i];
			
			
		}
		System.out.println("total price"+totalPrice);
		
	}
}
