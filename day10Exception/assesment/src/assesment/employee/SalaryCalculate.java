package assesment.employee;

import java.util.ArrayList;
import java.util.List;

public class SalaryCalculate {
	public static void main(String[] args) {
		List<Employee> employees=new ArrayList<Employee>();
		
		FullTimeEmployee f1=new FullTimeEmployee("riswan", 30000);
		ContractEmployee c1=new ContractEmployee("ussain", 25000);
		FullTimeEmployee f2=new FullTimeEmployee("kaif", 19000);
		ContractEmployee c2=new ContractEmployee("ranga", 35262);
		
		employees.add(c1);
		employees.add(c2);
		employees.add(f1);
		employees.add(f2);
		for(Employee emps:employees) {
			if(emps instanceof ContractEmployee) {
				System.out.println(emps.getName() +" : "+(emps.getSalary()+500)+" contract");
			}else if(emps instanceof FullTimeEmployee) {
				System.out.println(emps.getName() +" :"+(emps.getSalary()+(emps.getSalary()*20/10)) +" full time");
			}
		}
		
	}
}
