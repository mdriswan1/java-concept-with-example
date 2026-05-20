package task.three;

public class ShoppingDriver {
	public static void main(String[] args) {
		Shoppingcart s1=new Shoppingcart(1, "flask", 5, 200);
		Shoppingcart s2=new Shoppingcart();
		
		s2.setCartid(2);
		s2.setName("plastic bottle");
		s2.setQuantity(8);
		s2.setPrice(80);
		Shoppingcart s3=new Shoppingcart(3, "steel bottel", 6, 300);
		
		System.out.println(gettotal(s3));
		
		
	}
	
	public static double gettotal(Shoppingcart s) {
		return (s.getPrice()*s.getQuantity());
	}
}
