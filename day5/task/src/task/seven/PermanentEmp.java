package task.seven;

public final class PermanentEmp  extends Employee{
	private double bonus;

	public double getBonus() {
		return bonus;
	}

	public void setBonus(double bonus) {
		this.bonus = bonus;
	}
	@Override
	public void displayEmp() {
		PermanentEmp pe=(PermanentEmp)this;
		System.out.println("employee id "+pe.getEid());
		System.out.println("Employee name"+pe.getEname());
		System.out.println("Employee salary"+pe.getSalary());
		System.out.println("emp contract year"+pe.getBonus());
	}
}
