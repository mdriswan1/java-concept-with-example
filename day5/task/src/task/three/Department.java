package task.three;

import java.util.List;

public class Department {
	private int  deptid;
	private String deptName;
	private List<String> list;
	
	
	
	
	public void addemp(String name) {
		list.add(name);
	}
	
	
	
	public List<String> getList() {
		return list;
	}
	public void setList(List<String> list) {
		this.list = list;
	}
	public int getDeptid() {
		return deptid;
	}
	public void setDeptid(int deptid) {
		this.deptid = deptid;
	}
	public String getDeptName() {
		return deptName;
	}
	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}



	@Override
	public String toString() {
		return "Department [deptid=" + deptid + ", deptName=" + deptName + ", list=" + list + "]";
	}
	
	
}
