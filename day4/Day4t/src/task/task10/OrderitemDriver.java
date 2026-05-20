package task.task10;

public class OrderitemDriver {
	public static void main(String[] args) {
		OrderItem o1=new OrderItem(1, "laptop", 6, 15000);
		o1.printdetails();
		OrderItem o2=new OrderItem();
		o2.setItemid(2);
		o2.setProductname("mobile");
		o2.setQuantity(3);
		o2.setUnitperprice(20000);
		o2.printdetails();
		OrderItem o3=new OrderItem(o2);
		o3.setItemid(3);
		o3.setProductname("watch");
		o3.printdetails();
		
	}
}
