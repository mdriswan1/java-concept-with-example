package list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WorkingWithList {
	public static void main(String[] args) {
		List<String> names = new ArrayList<String>();
		names.add("arun");
		names.add("bala");
		names.add("charan");
		System.out.println("size : " + names.size());
		System.out.println("contains bala? " + names.contains("bala"));

		names.remove("bala");
		System.out.println("after removal : " + names);
		names.set(1, "rakesh");
		List<String> names2 = Arrays.asList("dev", "esha");
		names.addAll(names2);

		System.out.println("after add all " + names);
		names.removeIf(n -> n.startsWith("d"));

		System.out.println("after removeif: " + names);
		System.out.println("\nELement at index 0: " + names.get(0));

		System.out.println("\nIterating using for- each: ");
		for (String name : names) {
			System.out.println(name);
		}
		
		List<String> list2=names;
		
		names.clear();

		System.out.println("\n is Empty? " + names.isEmpty());
		
		
		System.out.println("list2 is empty "+list2.isEmpty());
	}
}
