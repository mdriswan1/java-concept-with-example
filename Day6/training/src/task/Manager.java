package task;

public class Manager extends Employee {
	private int teamSize;
	private double deptBudget;
	public Manager(String name, double sal, int empid, int teamSize, double deptBudget) {
		super(name, sal, empid);
		this.teamSize = teamSize;
		this.deptBudget = deptBudget;
	}
	@Override
	public void calculateSalary() {
		// TODO Auto-generated method stub
		
	}
	public int getTeamSize() {
		return teamSize;
	}
	public void setTeamSize(int teamSize) {
		
		if(teamSize >0) {
			this.teamSize = teamSize;
		}
	}
	public double getDeptBudget() {
		return deptBudget;
	}
	public void setDeptBudget(double deptBudget) {
		if(deptBudget>0) {
			this.deptBudget = deptBudget;
		}
	}
	
	
}
