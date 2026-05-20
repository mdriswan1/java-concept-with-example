package queue;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

import set.Employee;

public class WorkingWithPriorityQueue {
	public static void main(String[] args) {
		PriorityQueue<Integer> pq1 = new PriorityQueue<Integer>();
		PriorityQueue<String> pq2 = new PriorityQueue<String>();
		PriorityQueue<Employee> pq3 = null;

		pq1.add(1);
		pq1.add(5);
		pq1.add(3);
		pq1.add(5);
		System.out.println(pq1);
		String[] str = { "deva", "sharma", "abishek", "robin" };
		List<String> list = Arrays.asList(str);
		pq2.addAll(list);
		System.out.println(pq2);

		Comparator<Employee> employee_order = new Comparator<Employee>() {

			@Override
			public int compare(Employee o1, Employee o2) {
				return Integer.compare(o1.getAge(), o2.getAge());
			}
		};

		pq3 = new PriorityQueue<Employee>(employee_order);
		pq3.add(new Employee("bala", 25));
		pq3.add(new Employee("riswan", 23));
		pq3.add(new Employee("mohan", 24));
		pq3.add(new Employee("karthick", 22));
		System.out.println(pq3);

	}
}
