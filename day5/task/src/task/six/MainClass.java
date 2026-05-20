package task.six;

import java.util.ArrayList;
import java.util.List;
import java.util.*;
public class MainClass {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Contract c1=new Contract();
		c1.setEid(1);
		c1.setName("riswan");
		c1.setSal(77865);
		
		PermanentEmp pe=new PermanentEmp();
		pe.setEid(2);
		pe.setName("ussain");
		pe.setSal(44567);
		
		
		List<Employee> emp=new ArrayList<Employee>();
		emp.add(pe);
		emp.add(c1);
		
		
		for(Employee emps:emp) {
			if(emps instanceof PermanentEmp) {
				PermanentEmp pe1=(PermanentEmp)emps;
				System.out.println("enter the bonus");
				double bonus=sc.nextDouble();
				pe1.setBonus(bonus);
				
			}else if(emps instanceof Contract) {
				Contract c1e=(Contract)emps;
				
				System.out.println("enter the years for contract ");
				int contract=sc.nextInt();
				c1e.setYear(contract);
				
			}
		}
		
		
		
		
		
	}
}
