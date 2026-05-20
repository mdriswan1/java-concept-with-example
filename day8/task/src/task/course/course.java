package task.course;

import java.util.List;

public class course {
	private int courseid;
	private String coursename;
	private List<Student> students;
	public course(int courseid, String coursename, List<Student> students) {
		super();
		this.courseid = courseid;
		this.coursename = coursename;
		this.students = students;
	}
	
	public void addStudent(Student stu) {
		
		students.add(stu);
		System.out.println("student added");
	}

	@Override
	public String toString() {
		return "course [courseid=" + courseid + ", coursename=" + coursename + "]";
	}
	
	
	
}
