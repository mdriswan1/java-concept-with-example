package serialization;

import java.io.Serializable;

public class Employee implements  Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -1665299952780833803L;
	int id;
	String name;
	public Employee(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
}
