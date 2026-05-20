package task.association_aggregration;

public class Patient {
	private String name;

	public Patient(String name) {
		super();
		this.name = name;
	}

	@Override
	public String toString() {
		return "Patient [name=" + name + "]";
	}
	
}
