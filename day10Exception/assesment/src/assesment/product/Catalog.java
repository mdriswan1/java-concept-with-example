package assesment.product;

import java.util.List;

public class Catalog {
	private List<Category> category;

	public List<Category> getCategory() {
		return category;
	}

	public void setCategory(List<Category> category) {
		this.category = category;
	}
	public void addCategory(Category cat) {
		this.category.add(cat);
	}

	public Catalog(List<Category> category) {
		super();
		this.category = category;
	}

	@Override
	public String toString() {
		return "Catalog [category=" + category + "]";
	}
	
}
