package utils.utility;

import java.util.Objects;

public class Student {
	private String id;
	private String name;
	private Integer marks;
	public Student(String id, String name, Integer marks) {
		
		this.id = Objects.requireNonNull(id,"is cannot be null");
		this.name =Objects.requireNonNull(name,"is cannot be null");
		this.marks =Objects.requireNonNull(marks,"is cannot be null");
	}
	public static void main(String[] args) {
		Student s1=new Student("a123", "riswan", 53);
		Student s2=new Student("a233", "mohamed ", null);
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		result = prime * result + ((marks == null) ? 0 : marks.hashCode());
		result = prime * result + ((name == null) ? 0 : name.hashCode());
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		if (marks == null) {
			if (other.marks != null)
				return false;
		} else if (!marks.equals(other.marks))
			return false;
		if (name == null) {
			if (other.name != null)
				return false;
		} else if (!name.equals(other.name))
			return false;
		return true;
	}
	
	
}
