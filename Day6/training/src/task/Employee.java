package task;

public abstract class Employee {
	private String name;
	private double sal;
	private int empid;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSal() {
		return sal;
	}
	public void setSal(double sal) {
		this.sal = sal;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public Employee(String name, double sal, int empid) {
		
		this.name = name;
		this.sal = sal;
		this.empid = empid;
	}
	public abstract void calculateSalary();
	
}
