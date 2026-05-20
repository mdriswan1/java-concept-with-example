package jdbc.start;

public class EmployeeDto {
	private int empid;
	private String empName;
	private double salary;

	private int deptid;
	private String email;
	private String phone;
	
	public EmployeeDto(int empid, String empName, double salary, int deptid, String email, String phone) {
		super();
		this.empid = empid;
		this.empName = empName;
		this.salary = salary;
		this.deptid = deptid;
		this.email = email;
		this.phone = phone;
	}

	public int getEmpid() {
		return empid;
	}

	public void setEmpid(int empid) {
		this.empid = empid;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public int getDeptid() {
		return deptid;
	}

	public void setDeptid(int deptid) {
		this.deptid = deptid;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	@Override
	public String toString() {
		return "EmployeeDto [empid=" + empid + ", empName=" + empName + ", salary=" + salary + ", deptid=" + deptid
				+ ", email=" + email + ", phone=" + phone + "]";
	}

}
