package task.course;

import java.util.List;

public class Student {
	private String name;
	private int stdid;
	private List<course> courses;
	public Student(String name, int stdid, List<course> courses) {
		super();
		this.name = name;
		this.stdid = stdid;
		this.courses = courses;
	}
	public void addCourse(course cou) {
		courses.add(cou);
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", stdid=" + stdid +  "]";
	}
	public void showCourse() {
		System.out.println(this);
		for(course c:courses) {
			System.out.println(c);
		}
	}
	
}
