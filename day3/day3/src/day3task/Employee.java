package day3task;

public class Employee {
	private String name;
	private String department;
	private float salary;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public float getSalary() {
		return salary;
	}
	public void setSalary(float salary) {
		this.salary = salary;
	}
	
	
	public static void main(String[] args) {
		Employee riswan=new Employee();
		Employee ussain=new Employee();
		Employee ranga=new Employee();
		
		
		
		riswan.setName("riswan");
		riswan.setDepartment("development");
		riswan.setSalary(12000);
		
		
		System.out.println(riswan.name);
		System.out.println(riswan.department);
	
	}
}
