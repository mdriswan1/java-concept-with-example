package functionalprog.basic;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class SideEffect {
	int count;
	public static void main(String[] args) {
		SideEffect se=new SideEffect();
		se.increment(10);
	}
	
	public void increment(int x) {
		count++;
		System.out.println(x);
	}
	String []arr=new String[] {"A","B","C"};
	public String getElement(String[] arr) {
		List<String> list=Arrays.asList(arr);
		return arr[1];
	}
	
	
	
//	x=method1;
//	public void method1(method2 m2) {
//		
//	}
//	public void method2() {
//		return method3;
//	}
//	
//	public void method3() {
//		
//	}
	
	
}
