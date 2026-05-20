package task.three;

public class Shoppingcart {
	private int cartid;
	private String name;
	private int quantity;
	private double price;
	public int getCartid() {
		return cartid;
	}
	public void setCartid(int cartid) {
		this.cartid = cartid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public Shoppingcart(int cartid, String name, int quantity, double price) {
		super();
		this.cartid = cartid;
		this.name = name;
		this.quantity = quantity;
		this.price = price;
	}
	public Shoppingcart() {
		
	}
	
}
