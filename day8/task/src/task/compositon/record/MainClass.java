package task.compositon.record;

import java.util.ArrayList;

public class MainClass {
	public static void main(String[] args) {
		Orderitem o1=new Orderitem("mobile", 2, 30000);
		Orderitem o2=new Orderitem("laptop", 1, 30000);
		
		Order r1=new Order(new ArrayList<Orderitem>());
		r1.additems(o1);
		r1.additems(o2);
		
		r1.summaryOrder();
	}
}
