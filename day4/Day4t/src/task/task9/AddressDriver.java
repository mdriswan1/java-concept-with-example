package task.task9;

public class AddressDriver {
	public static void main(String[] args) {
		Address a1=new Address("ranga street", "chennai", 600005);
		Address s2=new Address(a1);
		s2.setCity("madurai");
		System.out.println(a1);
		System.out.println(s2);
	}
}
