package functionalprog.basic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class CreateLamdaExpression {
	public static void main(String[] args) {
		
		Runnable blockCode=()->System.out.println("block of code");
		Thread t=new Thread(new Runnable() {
			public void run() {
				System.out.println("running in  annoymous class");
			}
		});
		t.start();
		
		
		Thread t2=new Thread(()->System.out.println("running in lamda expression"));
		t2.start();
		Thread t3=new Thread(blockCode);
		t3.start();
		
		Comparator<String> comparator=(s1,s2)->s1.compareTo(s2);
		String[]arr=new String[] {"c","a","b"};
		List<String> list=Arrays.asList(arr);
		Collections.sort(list,comparator);
		System.out.println(list);
		
	}
	
	
	
}
