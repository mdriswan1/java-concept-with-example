package task.task10;

public class OrderItem {
	private int itemid;
	private String productname;
	private int quantity;
	private double unitperprice;
	public int getItemid() {
		return itemid;
	}
	public void setItemid(int itemid) {
		this.itemid = itemid;
	}
	public String getProductname() {
		return productname;
	}
	public void setProductname(String productname) {
		this.productname = productname;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getUnitperprice() {
		return unitperprice;
	}
	public void setUnitperprice(double unitperprice) {
		this.unitperprice = unitperprice;
	}
	public OrderItem(int itemid, String productname, int quantity, double unitperprice) {
		super();
		this.itemid = itemid;
		this.productname = productname;
		this.quantity = quantity;
		this.unitperprice = unitperprice;
	}
	public OrderItem() {
		
	}
	public OrderItem(OrderItem item) {
		this.itemid=item.itemid;
		this.quantity=item.quantity;
		this.unitperprice=item.unitperprice;
		this.productname=item.productname;
	}
	
	public double calculatesubtotal() {
		return (this.quantity*this.unitperprice);
	}
	public void printdetails() {
		System.out.println(this.itemid);
		System.out.println("product name"+this.productname);
		System.out.println("unit perprice"+this.unitperprice);
		System.out.println("quantity"+this.quantity);
		System.out.println("total price "+this.calculatesubtotal());
	}
	
	
}
