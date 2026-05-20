package methodreference;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

import functionalprog.basic.Employee;

public class MethodRef {
	public static void main(String[] args) {
		
		Function<String, String> upper=(s)->s.toUpperCase();
		
		System.out.println(upper.apply("welcome"));
		
		Function<String, String> upper2=String::toUpperCase;
		System.out.println(upper2.apply("vastpro"));
		
		Function<String, Integer> func=s->s.length();
		Function<String, Integer> func2=String::length;
		
		Consumer<String> printer=s->System.out.println(s);
		
		Consumer<String> printer2=System.out::println;
		printer2.accept("heloo");
		
		Predicate<String> isEmpty=s->s.isEmpty();
		isEmpty=String::isEmpty;
		
		Function<Double, Double> sqrt=x->Math.sqrt(x);
		sqrt=Math::sqrt;
		sqrt.apply(24.0);
		
		BiFunction<Integer, Integer, Integer> maxFunc=(a,b)->Math.max(a, b);
		maxFunc=Math::max;
		Supplier<StringBuilder> builder=()->new StringBuilder();
		builder=StringBuilder::new;
		
		String greeting="hello world";
//		Supplier<Integer> supplier=()->greeting.length();
//		supplier =String::length;
		
		Comparator<String> comp=(a,b)->a.compareTo(b);
		
		comp=String::compareTo;
		System.out.println("comparing Strings : "+comp.compare("java","python"));
		
		UnaryOperator<String> trim =s->s.trim();
		trim=String::trim;
		Supplier<ArrayList<String>> supplier=()->new ArrayList();
		supplier=ArrayList::new;
		
		Function<Integer, int[]> arrayCreator=size->new int[size];
		
//		arrayCreator=Integer::new;
		
		
//		BiFunction<String, String, Employee> createEmp=(x,y)->new Employee(x, y);
//		createEmp=Employee::new;
		
		
		
		
		
		
		
		Runnable task=()->System.out.println("running .....");
		
	}
}
