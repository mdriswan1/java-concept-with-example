package list;



import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

public class WorkingWithVector {
	public static void main(String[] args) {
		Vector<String> names = new Vector<>();
		names.add("arun");
		names.add("mohan");
		names.add("charan");
		names.add("dev");

		System.out.println("vector elements " + names);
		System.out.println("Element at index 2: " + names.get(2));
		names.set(1, "ussain");
		names.remove("dev");
		System.out.println("size " + names.size());
		System.out.println("capacity " + names.capacity());
		
		Iterator<String> iter=names.iterator();
		System.out.println("\nGetting the names using iterator ");
		while(iter.hasNext()) {
			String s=iter.next();
			System.out.println(s);
			if(s.startsWith("c")) {
				iter.remove();
			}
		}
		Enumeration<String> enumerate=names.elements();
		
		System.out.println("\nGetting the names using Enumeration");
		while(enumerate.hasMoreElements()) {
			System.out.println(enumerate.nextElement());
			
			
		}

	}
}
