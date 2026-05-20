package task.association_aggregration;

import java.util.List;

public class Hospital {
	private List<Doctor> doctors;
	

	public List<Doctor> getDoctors() {
		return doctors;
	}


	public void setDoctors(List<Doctor> doctors ) {
		this.doctors = doctors;
	}


	public Hospital(List<Doctor> doctors) {
		this.doctors=doctors;
	}
	
	public void addDoctor(Doctor doc) {
		this.doctors.add(doc);
	}
	
	
	public void displayInformation() {
		System.out.println(this);
	}


	@Override
	public String toString() {
		return "Hospital [doctors=" + doctors + "]";
	}
	
	
}
