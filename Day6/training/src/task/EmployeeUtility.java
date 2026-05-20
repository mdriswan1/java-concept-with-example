package task;

public class EmployeeUtility {
	public void displayEmployeeDetails(Employee e) {
		if(e instanceof PermanentEmployee) {
			PermanentEmployee p1=(PermanentEmployee)e;
			System.out.println("Employeee id :"+p1.getEmpid());
			System.out.println("Employee name :"+p1.getName());
			System.out.println("Employeee sal :"+p1.getSal());
			System.out.println("Employeee Bonus :"+p1.getBonus());
		}else if(e instanceof ContractEmployee){
			ContractEmployee c1=(ContractEmployee)e;
			System.out.println("Employeee id :"+c1.getEmpid());
			System.out.println("Employee name :"+c1.getName());
			System.out.println("Employeee sal :"+c1.getSal());
			System.out.println("Employee contract :"+c1.getYears());
		}else if(e instanceof Manager) {
			Manager m1=(Manager)e;
			System.out.println("Manager id :"+m1.getEmpid());
			System.out.println("Manager name :"+m1.getName());
			System.out.println("Manager sal :"+m1.getSal());
			System.out.println("team size :"+m1.getTeamSize());
			System.out.println("team budget :"+m1.getDeptBudget());
		}
	}
}
