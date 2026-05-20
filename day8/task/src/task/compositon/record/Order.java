package task.compositon.record;

import java.util.List;

public class Order {
	List<Orderitem> items;
	
	
	
	
	
	public Order(List<Orderitem> items) {
		super();
		this.items = items;
	}
	
	public void additems(Orderitem item) {
		this.items.add(item);
	}

	public void calculateTotal() {
		double totalPrice=0;
		for(Orderitem order:items) {
			totalPrice+=(order.price()*order.quality());
		}
		System.out.println("total price :" +totalPrice);
	}
	
	public void summaryOrder() {
		for(Orderitem order:items) {
			System.out.println("product name ="+order.itemName()+": "+"price ="+order.price()*order.quality());
			
		}
		this.calculateTotal();
	}
}
