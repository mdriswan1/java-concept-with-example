package task.two;

public class Employee {
	private int eid;
	private String ename;
	private double salary;
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		if(salary>=0) {
			this.salary = salary;
		}else {
			System.out.println("invalid salary ");
		}
		
	}
	
	public void displayEmp() {
		System.out.println("employee id "+this.getEid());
		System.out.println("Employee name"+this.getEname());
		System.out.println("Employee salary"+this.getSalary());
	}
	
}
