package task.association_aggregration;

import java.util.ArrayList;

public class MainClass {
	public static void main(String[] args) {
		Hospital h1=new Hospital(new ArrayList<Doctor>());
		Doctor d1=new Doctor("riswan",new ArrayList<Patient>());
		
		
		Patient p1=new Patient("ussain");
		
		
		Patient p2=new Patient("riswan");
		
		d1.addPatient(p2);
		d1.addPatient(p1);
		h1.addDoctor(d1);
		
		h1.displayInformation();
	}
}
