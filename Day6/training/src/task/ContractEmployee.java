package task;

public class ContractEmployee extends Employee{
	private double years;

	public ContractEmployee(String name, double sal, int empid, double years) {
		super(name, sal, empid);
		this.years = years;
	}

	public double getYears() {
		return years;
	}

	public void setYears(double years) {
		this.years = years;
	}

	@Override
	public void calculateSalary() {
		// TODO Auto-generated method stub
		
	}
	
}
