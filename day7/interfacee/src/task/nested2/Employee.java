package task.nested2;

public class Employee {
	private int id;
	private String name;
	private double salary;
	
	
	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	


	public Employee() {
		
	}



	public class ReportGenerated{

		public void displayDetails() {
			Employee e=new Employee(1, "riswan", 75654);
			System.out.println("name :"+e.name);
			System.out.println("id :"+e.id);
			System.out.println("salary "+e.salary);
		}
		
		
		
		
	}
	
}
