package task.aggregation;

import java.util.ArrayList;
import java.util.List;

import task.aggregation.Employee;

public class Department {
	private int deptid;
	private String deptname;
	private List<Employee> employees;
	
	
	

	public Department(int deptid, String deptname, List<Employee> employees) {
		super();
		this.deptid = deptid;
		this.deptname = deptname;
		this.employees = employees;
	}


	public void addEmployee(Employee e) {
		employees.add(e);
	}
	
	
	public void displayDetails() {
		System.out.println("dept id "+this.deptid);
		System.out.println("dept name "+this.deptname);
		for(Employee emp:employees) {
			System.out.println(emp);
		}
	}
}
