package assesment.product;

import java.util.List;

public class Category {
	List<Product> products;

	public Category(List<Product> products) {
		super();
		this.products = products;
	}

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}
	public void addProuct(Product product) {
		this.products.add(product);
	}

	@Override
	public String toString() {
		return "Category [products=" + products + "]";
	}
	
}
