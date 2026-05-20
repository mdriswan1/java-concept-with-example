package task11;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Student implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3330760732497647038L;
	
	private String name;
	private char grade;
	
	
	
	public Student(String name, char grade) {
		super();
		this.name = name;
		this.grade = grade;
	}
	



	@Override
	public String toString() {
		return "Student [name=" + name + ", grade=" + grade + "]";
	}




	public static void main(String[] args) throws ClassNotFoundException {
			Student s1=new Student("riswan",'a');
			double english=50;
			double tamil=60;
			
		try (ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream("task/students.bin",true));
				DataOutputStream dot=new DataOutputStream(new FileOutputStream("task/students.bin",true)) ;
				ObjectInputStream onp=new ObjectInputStream(new FileInputStream("task/students.bin"));
				DataInputStream dip=new DataInputStream(new FileInputStream("task/students.bin"))){
				
				out.writeObject(s1);
				dot.writeDouble(tamil);
				dot.writeDouble(english);
				
				System.out.println((Student) onp.readObject() );
				System.out.println(dip.readDouble());
				System.out.println(dip.readDouble());
				
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
	}
}
