package task.seven;

public sealed class Employee permits PermanentEmp,Contract{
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
	
	public static void generateReport(Employee e) {
		if(e instanceof PermanentEmp) {
			PermanentEmp pe=(PermanentEmp)e;
			System.out.println("employee id "+pe.getEid());
			System.out.println("Employee name"+pe.getEname());
			System.out.println("Employee salary"+pe.getSalary());
			System.out.println("emp contract year"+pe.getBonus());
		}else if(e instanceof Contract) {
			Contract c=(Contract)e;
			System.out.println("employee id "+c.getEid());
			System.out.println("Employee name"+c.getEname());
			System.out.println("Employee salary"+c.getSalary());
			System.out.println("emp contract year"+c.getYear());
			
		}
	}
	
}
