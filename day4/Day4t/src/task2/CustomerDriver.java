package task2;

public class CustomerDriver {
	public static void main(String[] args) {
		Customer c1=new Customer(1, "ussain", "ussain@gmail.com", 0);
		c1.setPhone(93489492844l);
		System.out.println("name :"+c1.getName()+":"+"customer id :"+c1.getCustomerid()+" :"+"email :"+c1.getEmail());
		Customer c2=new Customer(2, "riswna", "riswan@gmail.com", 9940343045l);
		Customer c3=new Customer(3, "mohamed", "mohamed@gmail.com", 7556688753l);
		System.out.println(c2);
		System.out.println(c3);
	}
}
