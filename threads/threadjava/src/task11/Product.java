package task11;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Product implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -6545371183987193387L;
	private int productId;
	private String proName;
	private double salary;

	public Product(int productId, String proName, double salary) {

		this.productId = productId;
		this.proName = proName;
		this.salary = salary;
	}
	

	@Override
	public String toString() {
		return "Product [productId=" + productId + ", proName=" + proName + ", salary=" + salary + "]";
	}


	public static void main(String[] args) {
		Product p1 = new Product(1, "laptop", 30000);
		Product p2 = new Product(2, "mobile", 34000);
		Product p3 = new Product(3, "watch", 28000);
		Product p4 = new Product(4, "airpots", 23000);

		List<Product> list = new ArrayList<Product>();
		list.add(p1);
		list.add(p2);
		list.add(p3);
		list.add(p4);
		try (ObjectOutputStream op = new ObjectOutputStream(new FileOutputStream("task.list.bin"));
				ObjectInputStream ip = new ObjectInputStream(new FileInputStream("task.list.bin"))) {
				op.writeObject(list);
				op.flush();
				List<Product> li=(ArrayList<Product>) ip.readObject();
				for(Product lists:li ) {
					System.out.println(lists);
				}
		} catch (IOException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
			
		}
	}

}
