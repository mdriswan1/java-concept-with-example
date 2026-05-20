package functionalprog.basic;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

public class Employee {
	private String firstName;
	private String lastname;
	private int deptID;
	private double salary;

	public String getFirstName() {
		return firstName;
	}

	public String getLastname() {
		return lastname;
	}

	public int getDeptID() {
		return deptID;
	}

	public double getSalary() {
		return salary;
	}

	public Employee(String firstName, String lastname, int deptID, double salary) {
		this.firstName = firstName;
		this.lastname = lastname;
		this.deptID = deptID;
		this.salary = salary;
	}
	
	public static void main(String[] args) {
		Employee e1=new Employee("mohamed", "riswan", 101, 589098);
		String greet="welcome ";
		e1=null;
//		Function<Employee, String> concat=(e2)->e2.firstName+" ".concat(e2.lastname);
//		
//		BiFunction<Employee, String, String> greetwithname=(emp,grt)->{
//			 grt=grt+"mr";
//			 return grt+" "+emp.getFirstName()+ " "+emp.getLastname();
//		};
//		System.out.println(concat.apply(e1));
//		
//		System.out.println(greetwithname.apply(e1, greet));
//		
		List<String> namelist=new ArrayList<String>();
		Function<Employee, String> fullname=(e1)->{
			try {
				namelist.add(e1.getFirstName()+" "+e1.getLastname());
				return greet+" "+e1.getFirstName()+" "+e1.getLastname();
			} catch (Exception e3) {
				// TODO: handle exception
				System.out.println(e3.getMessage());
				return null;
			}
		};
		
		System.out.println(fullname.apply(e1));
	}

	public Employee() {
		super();
	}

}
