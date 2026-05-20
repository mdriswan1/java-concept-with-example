package day8t.composition;

public class Bank {
	private String name;
	private Address address;
	public Bank(String name, String street,String city) {
		super();
		this.name = name;
		new Address(street, city);
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "Bank [name=" + name + ", address=" + address + "]";
	}
	
	
}
