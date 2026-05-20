package assesment.catlog;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner ;
public class Catelog {
	List<Category> categories;
	static Scanner sc=new Scanner(System.in);
	public Catelog() {
		super();
		this.categories = new ArrayList<Category>() ;
		System.out.println("enter how many category want to add");
		int item=sc.nextInt();
		for(int i=0;i<item;i++) {
			Category c=new Category();
			this.categories.add(c);
		}
	}
	@Override
	public String toString() {
		return "Catelog [categories=" + categories + "]";
	}
	
	
}
