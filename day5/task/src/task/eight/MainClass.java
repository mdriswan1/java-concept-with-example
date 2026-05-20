package task.eight;

public class MainClass {
	public static void main(String[] args) {
		Employee m1=new Manager(1, "riswan", 78775, 10, 16565453);
		Employee e1=new Employee(2, "hussain", 765356);
		m1.displayDetails();
		System.out.println("==================");
		e1.displayDetails();
	}
}
