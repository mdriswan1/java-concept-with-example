package task;

public class Intern extends Employee{
	private double stipend=10000;

	public Intern(String name, double sal, int empid, double stipend) {
		super(name, sal, empid);
		this.stipend = stipend;
	}

	@Override
	public void calculateSalary() {
		// TODO Auto-generated method stub
		
	}
	
}
