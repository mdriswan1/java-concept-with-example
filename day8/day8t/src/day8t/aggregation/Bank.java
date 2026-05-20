package day8t.aggregation;

import java.util.ArrayList;
import java.util.List;

public class Bank {
	private String name;
	private List<Customer> customer;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Customer> getCustomer() {
		return customer;
	}
	public void setCustomer(List<Customer> customer) {
		this.customer = customer;
	}
	public Bank(String name) {
		super();
		this.name = name;
		this.customer = new ArrayList<Customer>();
	}
	
	
	
	public void addCustomer(Customer cus) {
		customer.add(cus);
	}
	@Override
	public String toString() {
		return "Bank [name=" + name + ", customer=" + customer + "]";
	}
	
}

