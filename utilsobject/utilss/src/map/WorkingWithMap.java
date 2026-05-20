package map;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class WorkingWithMap {
	public static void main(String[] args) {
		Map<Integer, String> empHashMap = new HashMap<Integer, String>();
		Map<Integer, String> empLinkedHashMap = new LinkedHashMap<Integer, String>();
		Map<Integer, String> empTreeMap = new TreeMap<Integer, String>();
		Integer[] id = { 101, 102, 103, 104, 105, 106 };
		String[] names = { "riswan", "mani", "mohan", "zubair", "lokesh" };
		for (int i = 0; i < names.length; i++) {
			empHashMap.put(id[i], names[i]);
			empLinkedHashMap.put(id[i], names[i]);
			empTreeMap.put(id[i], names[i]);

		}
		System.out.println("employee1 " + empHashMap);
		System.out.println("\nemployee2 " + empLinkedHashMap);
		System.out.println("\nemployee3 " + empTreeMap);
		
		System.out.println("employee 102 "+empLinkedHashMap.get(102));
		
		System.out.println("is 103 is present "+empHashMap.containsKey(104));
		
		System.out.println("is deva is present "+empHashMap.containsKey("riswan"));
		
		
		empHashMap.remove(104);
		System.out.println("after removing key 104 "+empHashMap);
		
		
		empHashMap.replace(102, "reshma");
		
		System.out.println("after updating key 102 "+empHashMap );
//		empHashMap.remove(1000); just ignores
		
//		empHashMap.put(null, "mkxmkams");
		System.out.println("after adding null first null key "+empHashMap);
		
//		empHashMap.put(null, "mckme");
		System.out.println("second time we add the value will replace "+empHashMap );//not get any error
		
//		
//		empLinkedHashMap.put(null, "nafiya");
//		System.out.println(empLinkedHashMap);
//		empLinkedHashMap.put(null, "fathima");
//		
//		empTreeMap.put(null, "nafiya");
//		empTreeMap.put(null, "fathima");
		System.out.println(empTreeMap);
		
//		empHashMap.put(107,null);
		empTreeMap.put(107, null);
		empLinkedHashMap.put(107, null);
		System.out.println("emptree"+empTreeMap);
		System.out.println("emphashmap"+empLinkedHashMap);
		System.out.println("emphashmap"+empHashMap);
		
		
		
		System.out.println("keys :"+empHashMap.keySet());
		System.out.println("values  : "+empHashMap.values());
		
		
		
		System.out.println("\niterating through HashMap : ");
		for(Map.Entry<Integer, String>  entry:empHashMap.entrySet()) {
			System.out.println(entry.getKey() +"=> "+entry.getValue());
		}
		
		
		Map<Integer, String> map=Map.of(101,"riswan",102,"mohan",103,"ussai",104,"faizal",105,"rakesh",106,"ganesh",107,"zubair",108,"lokesh"
				,111,"sushmitha",112,"abinaya");
		
		Map<Integer, String> map3=Map.ofEntries(
				Map.entry(101,"john"),
				Map.entry(102,"manya"),
				Map.entry(103, "mohamed")
				);
		
		Map<Integer, String> map4=Collections.singletonMap(101, "riswan");
		
		
		Map<Integer, String> copy=new HashMap<Integer, String>(empHashMap);
		System.out.println(empHashMap);
		
		
		Map<Integer, String > map5= Map.copyOf(empHashMap);
				
 	}
}
