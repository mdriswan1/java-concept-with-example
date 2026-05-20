package task.eight;

public class Employee {
	private int eid;
	private String name;
	private double sal;
	public Employee(int eid, String name, double sal) {
		super();
		this.eid = eid;
		this.name = name;
		this.sal = sal;
	}
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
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
	public void displayDetails() {
		System.out.println("employee id :"+this.getEid());
		System.out.println("employee name "+this.getName());
		System.out.println("employee sal "+this.getSal());
	}
}
