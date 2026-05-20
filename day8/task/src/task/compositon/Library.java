package task.compositon;

import java.util.ArrayList;
import java.util.List;

public class Library {
	private List<Book> books;

	public Library(List<Book> books) {
		
		this.books = books;
		
		Book b1=new Book("rich dad ", 1);
		Book b2=new Book("poor dad", 2);
		this.books.add(b2);
		this.books.add(b1);
		
		
	}

	@Override
	public String toString() {
		return "Library [books=" + books + "]";
	}
	
	
	
	
}
