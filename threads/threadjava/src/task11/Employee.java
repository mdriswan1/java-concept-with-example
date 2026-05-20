package task11;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Employee implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2766523710781086489L;
	private int id;
	private String name;
	private double salary;
	
	public Employee(int id, String name, double salary) {
		
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}


	public static void main(String[] args) throws ClassNotFoundException {
		Employee e1=new Employee(1, "riswan", 30000);
		Employee e2=new Employee(2, "renga", 25000);
		Employee e3=new Employee(3, "vasu", 23000);
		
		try(ObjectOutputStream ot=new ObjectOutputStream(new FileOutputStream("task/Employees.bin",true));
				ObjectInputStream ip=new ObjectInputStream(new FileInputStream("task/Employees.bin"))){
				ot.writeObject(e1);
				ot.writeObject(e2);
				ot.writeObject(e3);
				
				
				Employee emp=(Employee) ip.readObject();
				Employee emp2=(Employee) ip.readObject();
				System.out.println(emp);
				System.out.println(emp2);
		}catch(IOException e) {
			System.out.println(e.getMessage());
		}
	}
}
