package task.association_aggregration;

import java.util.List;

public class Doctor {
	private String name;
	private List<Patient> patients;
	

	public String getName() {
		return name;
	}


	public void setName(String name ) {
		this.name = name;
	}


	public List<Patient> getPatients() {
		return patients;
	}


	public void setPatients(List<Patient> patients) {
		this.patients = patients;
	}


	public Doctor(String name,List<Patient> patients) {
		super();
		this.name = name;
		this.patients=patients;
	}
	
	public void addPatient(Patient p) {
		patients.add(p);
	}


	@Override
	public String toString() {
		return "Doctor [name=" + name + ", patients=" + patients + "]";
	}
	
	
}
