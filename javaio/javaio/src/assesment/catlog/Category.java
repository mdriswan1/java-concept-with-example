package assesment.catlog;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Category {
	List<Product> plist;
	static Scanner sc = new Scanner(System.in);

	public Category() {
		super();
		this.plist = new ArrayList<Product>();
		System.out.println("enter how many product want to add");
		int item = sc.nextInt();
		for (int i = 0; i < item; i++) {
			System.out.print("enter the product name ");
			String name=sc.next();
			sc.nextLine();
			System.out.println("enter the price");
			double price=sc.nextDouble();
			Product p=new Product(name,price);
			this.plist.add(p);
		}

	}

	@Override
	public String toString() {
		return "Category [plist=" + plist + "]";
	}
	

}
