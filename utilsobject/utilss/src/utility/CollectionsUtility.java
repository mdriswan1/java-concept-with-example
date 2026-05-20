package utility;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class CollectionsUtility {
	public static void main(String[] args) {
		List<String> list=new ArrayList<String>();
		list.add("orange");
		list.add("banana");
		list.add("apple");
		list.add("mango");
		list.add("banana");
		
		System.out.println("orginal list "+list);
		Collections.sort(list);
		System.out.println("\nafter sorting "+list);
		int index=Collections.binarySearch(list, "mango");
		System.out.println("index of apple "+index);
		
		int index2=Collections.binarySearch(list, "guava");
		System.out.println(index2);
		
		
		Collections.reverse(list);
		System.out.println("after reverse "+list);
		
		
		
		Collections.shuffle(list);
		System.out.println("after shuffle "+list);
		
		Collections.shuffle(list,new Random(5));
		System.out.println("after random "+list);
		
		System.out.println("before rotate "+list);
		Collections.rotate(list, -1);
		System.out.println("after roated "+list);
		
		System.out.println("min value: "+Collections.min(list));
		System.out.println("max value "+Collections.max(list));
		
		
		int freq=Collections.frequency(list, "banana");
		System.out.println("frequency of banana "+freq);
		List<String> list2=Arrays.asList("apple","date","dragon");
		boolean disjointResult=Collections.disjoint(list, list2);
		System.out.println("list and list 2 disjoint "+disjointResult);
	
		
		
		
		List<String> fullfill=new ArrayList<String>(Arrays.asList("x","y","z"));
		System.out.println("before fill: "+fullfill);
		Collections.fill(fullfill, "Filled");
		System.out.println("after fill "+fullfill);
		
		List<String> src=Arrays.asList("a","b","c");
		List<String> desc =new ArrayList<String>(Arrays.asList("1","2","3","4","5"));
		System.out.println("\n destination before copy :"+desc);
		Collections.copy(desc, src);
		System.out.println("destination after copy" +desc) ;
		
		List<String> immutableList=Collections.unmodifiableList(list);
		System.out.println("\nimmtable list "+immutableList);
		
		
		List<String> synclist=Collections.synchronizedList(new ArrayList(list));
		System.out.println("synchronized list "+synclist);
		
		List<String> singletonList=Collections.singletonList("only-one");
		System.out.println("singleton list "+singletonList);
	}
}
