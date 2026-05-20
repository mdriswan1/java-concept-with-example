package task.seven;

public final class Contract extends Employee {
	private double year;

	public double getYear() {
		return year;
	}

	public void setYear(double year) {
		this.year = year;
	}
	@Override
	public void displayEmp() {
		Contract c=(Contract)this;
		System.out.println("employee id "+c.getEid());
		System.out.println("Employee name"+c.getEname());
		System.out.println("Employee salary"+c.getSalary());
		System.out.println("emp contract year"+c.getYear());
		
	}
}
