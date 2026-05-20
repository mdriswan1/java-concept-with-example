package task.three;

import java.util.ArrayList;
import java.util.List;

public class MainClass {
	public static void main(String[] args) {
		Department d1=new Department();
		d1.setDeptid(1);
		d1.setDeptName("it");
		List<String> d1name=new ArrayList<String>();
		d1name.add("riswan");
		d1name.add("ussain");
		d1.setList(d1name);
		
		
		System.out.println(d1);
	}
}
