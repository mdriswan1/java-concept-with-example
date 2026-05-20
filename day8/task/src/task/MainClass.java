package task;

import java.util.ArrayList;

import task.aggregation.*;
import task.compositon.Library;
import task.course.Student;
import task.course.course;
import task.employee.Employee;
import task.employee.Employee.Builder;
import task.record.OrderRecord;

public class MainClass {
	public static void main(String[] args) {
		ConfigManager cf1=ConfigManager.getInstance("jdbc:mysql://localhost:3306", "3306", "mysql");
		ConfigManager cf2=ConfigManager.getInstance("jdbc:mysql://localhost:8080", "8080", "spring");
		
		System.out.println(cf1);
		System.out.println(cf2);
		
		OrderRecord or1=new OrderRecord("r101", "phone",20000 );
		OrderRecord or2=new OrderRecord("r102", "laptop",50000 );
		System.out.println(or1);
		System.out.println(or2);
		
		System.out.println(or1.hashCode());
		System.out.println(or2.hashCode());
		System.out.println(or1.equals(or2));
		
		
		Employee em1=new  Builder(1, "riswan").department("it").designation("software engineer").build();
		em1.displayDetails();
		
		
		course c1=new course(1, "java", new ArrayList<Student>());
		Student s1=new Student("riswan", 1, new ArrayList<course>());
		
		course c2=new course(2, "python", new ArrayList<Student>());
		Student s2=new Student("ussain", 2, new ArrayList<course>());
		
		course c3=new course(3, "sql", new ArrayList<Student>());
		Student s3=new Student("ranga", 3, new ArrayList<course>());
		
		
		c1.addStudent(s3);
		c1.addStudent(s2);
		c1.addStudent(s1);
		
		c2.addStudent(s3);
		c2.addStudent(s2);
		c2.addStudent(s1);
		
		c3.addStudent(s3);
		c3.addStudent(s2);
		c3.addStudent(s1);
		
		
		s1.addCourse(c3);
		s1.addCourse(c2);
		s1.addCourse(c1);
		
		s2.addCourse(c3);
		s2.addCourse(c2);
		s2.addCourse(c1);
		
		s3.addCourse(c3);
		s3.addCourse(c2);
		s3.addCourse(c1);
		
		s1.showCourse();
		
		
		System.out.println("-----------------------------");
		
		
		
		Department d1=new Department(1, "it", new ArrayList<task.aggregation.Employee>());
		
		task.aggregation.Employee e1=new task.aggregation.Employee(1, "riswan");
		task.aggregation.Employee e2=new task.aggregation.Employee(2, "ussain");
		
		d1.addEmployee(e2);
		d1.addEmployee(e1);
		
		d1.displayDetails();
		
		
		d1=null;
		System.out.println("-----------------------------after delete department");
		System.out.println(e1);
		
		System.out.println("--------------------------------------------------");
		Library l1=new Library(new ArrayList());
		System.out.println(l1);
		
		
		l1=null;
		System.out.println("-------------------------after destroy library");
		
		
		System.out.println(l1);
		
		System.out.println("-------------------------------------------------------");
		
		
		
	}
}
