package list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class EmployeeIterator {
	public static void main(String[] args) {
		List<Employee> employees = new ArrayList<Employee>();
		employees.add(new Employee("riswan", 23));
		employees.add(new Employee("ussain", 23));
		employees.add(new Employee("mohan", 25));
		employees.add(new Employee("renga", 23));

		Employee emp1 = new Employee();
		Employee emp2 = null;
	
		employees.add(emp1);
		employees.add(emp2);
		

//		for (Employee emp : employees) {
//			System.out.println(emp);
//			if (emp == null) {
//				employees.remove(emp);
//			}
//		}
		Iterator<Employee> itr = employees.iterator();
		ListIterator<Employee> itr2=employees.listIterator(employees.size());
		
		
		System.out.println("iteration employee list");
//		while (itr.hasNext()) {
//			Employee e = itr.next();
//			
//			if(e==null) {
//				itr.remove();
//			}
//			System.out.println(e);
//		}
		while (itr2.hasPrevious()) {
			Employee e = itr2.previous();
			System.out.println(e);
			
			
		}
		
//		System.out.println(employees);

	}
}
