package streams;

import java.util.ArrayList;
import java.util.List;

public class FlatMap {
	public static void main(String[] args) {
		Order o1=new Order(new ArrayList<String>());
		o1.getProducts().add("apple");
		o1.getProducts().add("samsung");
		o1.getProducts().add("moto");
		
		Order o2=new Order(new ArrayList<String>());
		o2.getProducts().add("lenova");
		o2.getProducts().add("dell");
		o2.getProducts().add("acer");
		
		
		
		
		List<Order> orders=new ArrayList<Order>();
		orders.add(o1);
		orders.add(o2);
		
		
//	List<String> productList=	orders.stream()
//		.flatMap(o->o.getProducts().stream().toList());
//		
//	System.out.println(productList);
	}
}
