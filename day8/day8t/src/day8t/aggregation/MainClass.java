package day8t.aggregation;

import java.util.ArrayList;

public class MainClass {
	public static void main(String[] args) {
		Bank b1=new Bank("iob");
		
		
		Customer c1=new Customer("hussain");
		Customer c2=new Customer("riswan");
		
		b1.addCustomer(c2);
		b1.addCustomer(c1);
		System.out.println(b1);
	}
}
