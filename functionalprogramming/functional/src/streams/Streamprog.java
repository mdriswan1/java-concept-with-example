package streams;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

public class Streamprog {
	public static void main(String[] args) {
		List<Integer> list1 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		List<String> list2 = List.of("arya", "riswan", "mohamed", "ussain");
		List<String> list3 = List.of("samunng", "lg", "lenova", "hp", "apple","panasnic", "lenova","pen");
		list1.stream().filter(n -> n % 2 == 0).forEach(System.out::println);

		List<String> list = list2.stream().map(String::toUpperCase).filter(n -> n.startsWith("A")).toList();

		list3.stream().forEach(System.out::println);
		System.out.println(list);

		System.out.println(list1.stream().filter(n -> n > 5).count());// it will return long datatype

		List<String> li = list3.stream().filter(n -> (n.length() > 4)).toList();
		System.out.println(li);

		Set<String> set1 = new HashSet<String>(li);
		System.out.println(set1);

		list1.stream().map(n -> n * n).forEach(System.out::println);

		list1.stream().sorted().forEach(System.out::println);

		List<String> sortcom = list3.stream().sorted((o1, o2) -> Integer.compare(o1.length(), o2.length())).toList();
		
		
		list3.stream().sorted(Comparator.comparingInt(String::length)).forEach(System.out::println);
		System.out.println(sortcom);
		
		System.out.println("=========================");
		
		
		list3.stream().distinct().forEach(System.out::println);
		
		System.out.println("================================");
		list3.stream().filter(n->
		!n.startsWith("p")).peek(System.out::println)
		.forEach(System.out::println);
		
		System.out.println("-------------------------------");
		
		list3.stream().distinct()
		.toList();
//		.forEach(System.out::println);
		
		String  l3=list3.stream().filter(n->
		!n.startsWith("p")).findAny().get();
		System.out.println(l3);
		System.out.println("-----=--=-=----=-=-=-=-=-");
		
	}
}
