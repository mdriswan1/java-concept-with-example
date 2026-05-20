package task;

public class ProductDriver {
	public static void main(String[] args) {
		Product p1=new Product(1, "mobile", 5, 15000);
		Product p2=new Product();
		p2.setName("laptop");
		p2.setPrice(50000);
		p2.setStock(10);
		p2.setProduct_id(2);
		System.out.println(p1);
		System.out.println(p2);
	}
}
