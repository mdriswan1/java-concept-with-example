package set;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class SortEmployeetreeSet {
	public static void main(String[] args) {
//		Comparator<Employee> employee_sort = new Comparator<Employee>() {
//
//			@Override
//			public int compare(Employee o1, Employee o2) {
//				// TODO Auto-generated method stub
//				int x = 0;
//				if(o1.getAge()==o2.getAge()) {
//					if(o1.getName()==o2.getName()) {
//					return 0;
//					}else {
//						return 1;
//					}
//				}
//				return Integer.compare(o1.getAge(), o2.getAge());
//			}
//		};

		Set<Employee> employee = new TreeSet<Employee>();
		employee.add(new Employee("arun", 45));
		employee.add(new Employee("bala", 18));
		employee.add(new Employee("charan", 54));
		employee.add(new Employee("esha", 18));
		employee.add(new Employee("esha", 22));
		
		
		Comparator<Employee> byname=new Comparator<Employee>() {
			
			@Override
			public int compare(Employee o1, Employee o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}
		};
		List<Employee> emplist=new ArrayList<Employee>(employee);
		Collections.sort(emplist,byname);
		for (Employee emp : employee) {
			System.out.println(emp);
		}
	}
}
