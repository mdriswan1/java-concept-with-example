package task;

public class Department {
	public void generateSalary(Employee[] emp) {
		for(Employee emps:emp) {
			if(emps instanceof PermanentEmployee) {
				PermanentEmployee p1=(PermanentEmployee)emps;
				p1.calculateSalary();
			}else if(emps instanceof ContractEmployee) {
				ContractEmployee c1=(ContractEmployee)emps;
				c1.calculateSalary();
			}
		}
	}
}	
