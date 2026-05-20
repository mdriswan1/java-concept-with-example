package training9.builder;

public class MainClass {
	 public static void main(String[] args) {
		Person user1=new Person.Builder("riswan", "riswan@gmail.com").age(23).hobby("footballer").proffession("software Engineer").build();
		
		
		
		Person user2=new Person.Builder("ussain", "ussain@gmail.com").build();
		
		
		System.out.println(user1);
		System.out.println(user2);
	}
}
