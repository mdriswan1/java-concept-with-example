package task;

public class PermanentEmployee extends Employee implements BonusEligibility{
	private double bonus;

	public double getBonus() {
		return bonus;
	}

	public void setBonus(double bonus) {
		this.bonus = bonus;
	}

	public PermanentEmployee(String name, double sal, int empid, double bonus) {
		super(name, sal, empid);
		this.bonus = bonus;
	}

	@Override
	public void calculateSalary() {
		
	}
	
	@Override
	public double calculateBonus(double salary) {
		
		return salary*0.15;
	}
}
