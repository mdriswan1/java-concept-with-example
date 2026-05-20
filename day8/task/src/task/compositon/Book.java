package task.compositon;

public class Book {
	private String name;
	private int id;
	public Book(String name, int id) {
		super();
		this.name = name;
		this.id = id;
	}
	@Override
	public String toString() {
		return "Book [name=" + name + ", id=" + id + "]";
	}
	
	
}
