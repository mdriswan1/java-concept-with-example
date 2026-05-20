package list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class CreatingLis {
	public static void main(String[] args) {
		List<String> arr_list = new ArrayList<String>();
		List<String> linkedList = new LinkedList<String>();
		arr_list.add("java");

		List<String> list2 = new ArrayList<String>(Arrays.asList("a", "b", "c"));
		list2.add("d");
		List<String> list3 = Arrays.asList("a", "b", "c"); // fixed size
//		list3.add("4);

		List<String> List4 = List.of("a", "b", "c"); // immutable list since java9
//		List4.add("u");
	  //list4.remove("b");

		List<String> orginallist = new ArrayList<String>();
		orginallist.add("a");
		orginallist.add("b");
		List<String> copylist = List.copyOf(orginallist);
		System.out.println("orginal list" + orginallist);
		System.out.println("copy list " + copylist);

		orginallist.add("c");
		orginallist.add(0, "d");
		System.out.println("orginal list " + orginallist);
		System.out.println("copy list " + copylist);

		List<String> list5 = Collections.singletonList("A");

		List<String> emptyList1 = Collections.emptyList();
		List<String> emptylist2 = List.of();

		List<String> list6 = Collections.nCopies(100, "java");
		List<String> list7 = Collections.synchronizedList(new ArrayList());
		list7.add("a");
		
		checkAnditerateListValues();

	}
	
	private static List<String> getValues(){
		List<String> list=null;
		if(list==null) {
			list=List.of();
			
		}
		return list;
	}
	
	
	public static void checkAnditerateListValues() {
		System.out.println("inside check");
		List<String>list=getValues();
		System.out.println("list "+list);
		for(String str:list) {
			System.out.println("str.length "+str.length());
		}
	}
}
