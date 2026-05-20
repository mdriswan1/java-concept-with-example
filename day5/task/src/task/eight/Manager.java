package task.eight;

public class Manager extends Employee {
	private int teamsize;
	private double departmentbug;
	public int getTeamsize() {
		return teamsize;
	}
	public void setTeamsize(int teamsize) {
		this.teamsize = teamsize;
	}
	public double getDepartmentbug() {
		return departmentbug;
	}
	public void setDepartmentbug(double departmentbug) {
		this.departmentbug = departmentbug;
	}
	public Manager(int eid, String name, double sal, int teamsize, double departmentbug) {
		super(eid, name, sal);
		this.teamsize = teamsize;
		this.departmentbug = departmentbug;
	}
	
	
	@Override
	public void displayDetails() {
		// TODO Auto-generated method stub
		super.displayDetails();
		Manager m=(Manager) this;
		
		System.out.println("team size :"+m.getTeamsize());
		System.out.println("team budget :"+m.getDepartmentbug());
	}
	
}
