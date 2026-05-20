package assesment2.task3;

public class Employee {
	private String name;
	private volatile double sal;

	public Employee(String name, double sal) {

		this.name = name;
		this.sal = sal;
	}
	public void incrementSalary(double salary) {
		this.sal=this.sal+salary;
		
	}
	
	public double  calulateTax() {
		return(this.sal-((12/100)*this.sal));
	}
	
	

}
