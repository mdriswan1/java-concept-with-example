package serialization;

import java.io.Serializable;

public class Student implements Serializable{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6296710823504498409L;
	static String schoolName="abc public school";
	transient String password;
	
	int rollnumber;
	String name;
	double mark;
	public Student(String password, int rollnumber, String name, double mark) {
		super();
		this.password = password;
		this.rollnumber = rollnumber;
		this.name = name;
		this.mark = mark;
	}
	@Override
	public String toString() {
		return "Student [password=" + password + ", rollnumber=" + rollnumber + ", name=" + name + ", mark=" + mark
			+"   schoool name "+schoolName	+ "]" ;
	}
	
	
}
