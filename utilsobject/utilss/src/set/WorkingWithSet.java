package set;

import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class WorkingWithSet {
	public static void main(String[] args) {
		String[] names= {"amit","priya","rahul","sunita","anil","kiran","sneha","rahul","vikram"};
		List<String> list=List.of("naren","john","ananya");
		
		Set<String> hasSet=new HashSet<String>();
		Set<String> linkedHasSet=new LinkedHashSet<String>();
		Set<String> treeSet=new TreeSet<String>();
		for(String name:names) {
			hasSet.add(name);
			linkedHasSet.add(name);
			treeSet.add(name);
		}
		
		Set<String> immutabelSet=Set.of("neha","rakesh");
		Set<String> unmodifiable=Collections.unmodifiableSet(new HashSet<String>(list));
		
//		immutabelSet.add("riswan");
//		unmodifiable.add("riswan");
		
		System.out.println("hashset+(unordered): "+hasSet);
		System.out.println("LinekedHashSet (insertion order) :"+linkedHasSet);
		System.out.println("treeset (sorted element) "+treeSet);
		System.out.println("immutable set "+immutabelSet);
		System.out.println("unmodifiedSet "+unmodifiable);
		
		System.out.println("\nset Size: "+hasSet.size());
		System.out.println("\n HashSet : "+hasSet.contains("vishal"));
		
		System.out.println("\nremove :"+hasSet.remove("anil"));
		
		System.out.println("\n hashset "+hasSet);
		hasSet.removeAll(list);
		System.out.println("\nhashset :"+hasSet);
		hasSet.addAll(list);
		System.out.println("\n HashSet : "+hasSet);
		
		
		TreeSet<String> treeset_rev=new TreeSet<String>(Collections.reverseOrder());
		for(String name:names) {
			treeset_rev.add(name);
		}
		System.out.println("\ntreeset_reverse :"+treeset_rev);
		TreeSet<String> treeSet2=new TreeSet<String>();
		for(String name:names) {
			treeSet2.add(name);
		}
		
		SortedSet<String> reverse_sorted=treeSet2.descendingSet();
		System.out.println("\nreversed sorted : "+reverse_sorted);
		
		Comparator<String> descendingNames=new Comparator<String>() {
			
			@Override
			public int compare(String o1, String o2) {
				// TODO Auto-generated method stub
				return o2.compareTo(o1);
			}
		};
		
		
		TreeSet<String> treeset3=new TreeSet<String>(descendingNames);
		
		for(String name:names) {
			treeset3.add(name);
		}
		System.out.println("\nsorting with comparator : "+reverse_sorted);
	}
}
