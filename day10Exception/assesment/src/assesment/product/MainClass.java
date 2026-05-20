package assesment.product;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class MainClass {
	public static void main(String[] args) {
		Category c1=new Category(new ArrayList<Product>());
		c1.products.add(new Product("mobile", 15000));
		c1.products.add(new Product("laptop", 50000));
		
		Category c2=new Category(new ArrayList<Product>()) ;
		c2.products.add(new Product("black sneaker", 2000));
		c2.products.add(new Product("shirt", 2500));
		
		
	
		Catalog cat=new Catalog(new ArrayList<Category>());
		cat.addCategory(c2);
		cat.addCategory(c1);
		System.out.println(cat);
		
		
	}
}
