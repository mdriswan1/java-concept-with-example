package task.task4;

public class Order {
	private int orderid;
	private String  c_Name;
	private double total_amount;
	private String shipping_Address;
	public int getOrderid() {
		return orderid;
	}
	public void setOrderid(int orderid) {
		this.orderid = orderid;
	}
	public String getC_Name() {
		return c_Name;
	}
	public void setC_Name(String c_Name) {
		this.c_Name = c_Name;
	}
	public double getTotal_amount() {
		return total_amount;
	}
	public void setTotal_amount(double total_amount) {
		this.total_amount = total_amount;
	}
	public String getShipping_Address() {
		return shipping_Address;
	}
	public void setShipping_Address(String shipping_Address) {
		this.shipping_Address = shipping_Address;
	}
	public Order(int orderid, String c_Name) {
		
		this.orderid=orderid;
		this.c_Name=c_Name;
	}
	
	
	public Order(int orderid, String c_Name, double total_amount, String shipping_Address) {
		this(orderid,c_Name);
		
		this.total_amount = total_amount;
		this.shipping_Address = shipping_Address;
		
	}
	
	@Override
	public String toString() {
		return "Order [orderid=" + orderid + ", c_Name=" + c_Name + ", total_amount=" + total_amount
				+ ", shipping_Address=" + shipping_Address + "]";
	}
	public Order() {
		
	}
}
