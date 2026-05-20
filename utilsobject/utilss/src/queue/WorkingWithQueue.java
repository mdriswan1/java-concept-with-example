package queue;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

import set.Employee;

public class WorkingWithQueue {
	public static void main(String[] args) {
		Queue<Employee> arr_queue=new ArrayDeque<Employee>();
		Queue<Employee> linked_queue=new LinkedList<Employee>();
		Employee e1=new Employee("arun",45);
		Employee e2=new Employee("riswan",23);
		Employee e3=new Employee("vignesh",43);
		Employee e4=new Employee("vasu",32);
		Employee e5=new Employee("mohan",24);
		arr_queue.add(e1);
		arr_queue.add(e2);
		arr_queue.add(e3);
		arr_queue.add(e4);
		arr_queue.add(e5);
		
		linked_queue.add(e1);
		linked_queue.add(e2);
		linked_queue.add(e3);
		linked_queue.add(e4);
		linked_queue.add(e5);
		
		System.out.println("arr_queue "+arr_queue);
		System.out.println("\nlinked list "+linked_queue);
		System.out.println("\nGetting elements using iterator");
		Iterator<Employee> iter=arr_queue.iterator();
		while(iter.hasNext()) {
			System.out.println(iter.next());
		}
		
		System.out.println("first element "+arr_queue.peek());
		System.out.println("first element: "+linked_queue.peek());
		
		System.out.println("removed using poll "+arr_queue.poll());
		System.out.println("remove using poll "+linked_queue.poll());
		
		System.out.println("arr_qeue "+arr_queue);
		
		
		System.out.println("removed using remove "+arr_queue.remove());
		System.out.println("removed using remove "+linked_queue.remove());
	}
}
