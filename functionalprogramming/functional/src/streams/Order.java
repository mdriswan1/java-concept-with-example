package streams;

import java.util.List;

public class Order {
	private List<String> products;

	public Order(List<String> products) {
		
		this.products = products;
	}

	public List<String> getProducts() {
		return products;
	}
	
	
}
