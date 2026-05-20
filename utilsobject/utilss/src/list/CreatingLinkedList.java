package list;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class CreatingLinkedList {
	public static void main(String[] args) {
		LinkedList<String> list1=new LinkedList<String>();
		list1.add("a");
		list1.add("b");
		
		List<String> base=List.of("a","b","c");
		LinkedList<String> list2=new LinkedList<String>(base);
		list2.add("d");
		
		LinkedList<String> list3=new LinkedList<String>(Arrays.asList("a","b","c"));
		
		list3.add("d");
		
		LinkedList<String> orginal=new LinkedList<String>();
		orginal.add("a");
		orginal.add("b");
		LinkedList<String> copy=new LinkedList<String>(orginal);
		
		
//		LinkedList<String> list=List.of("a","b");
//		LinkedList<String> list=List.copyOf(orginal);
//		LinkedList<String> list=Collections.emptyList();
//		LinkedList<String> list=Collections.singleton("a");
		
  		
	}
}
