package exception;

import java.util.ArrayList;
import java.util.List;

public class outofmemory {
	public static void main(String[] args) {
		List<Integer> list=new ArrayList<Integer>();
		int i=0;
		while(true) {
			list.add(100);
			System.out.println("running "+i++);
		}
	}
}
