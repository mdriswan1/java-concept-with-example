package task.employee;

public class Employee {
	private int empid;
	private String name;
	private String department;
	private String designation;
	private double salary;
	
	
	private Employee(Builder build) {
		this.department=build.department;
		this.designation=build.department;
		this.salary=build.salary;
		this.empid=build.empid;
		this.name=build.name;
	}
	
	
	
	public void displayDetails() {
		System.out.println("emp id :"+this.empid);
		System.out.println("emp name :"+this.name);
		System.out.println("emp desigination "+this.designation);
		System.out.println("department "+this.department);
		System.out.println("salary "+this.salary);
		
	}
	
	public static class Builder{
		private int empid;
		private String name;
		private String department;
		private String designation;
		private double salary;
		public Builder(int empid, String name) {
			
			this.empid = empid;
			this.name = name;
		}
		public Builder department(String department) {
			this.department=department;
			return this;
		}
		
		public Builder designation(String designation) {
			this.designation=designation;
			return this;
		}
		public Builder salary(double salary) {
			this.salary=salary;
			return this;
		}
		
		
		public Employee build() {
			return new Employee(this);
		}
		
		
	}
}
