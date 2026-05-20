package assesment.hospital;

public class AppoinmentSlot {
	private Pateint patient;

	public AppoinmentSlot(Pateint patient) {
		super();
		this.patient = patient;
	}

	public Pateint getPatient() {
		return patient;
	}

	public void setPatient(Pateint patient) {
		this.patient = patient;
	}
	
}
