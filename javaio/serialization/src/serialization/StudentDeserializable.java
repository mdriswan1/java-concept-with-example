package serialization;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class StudentDeserializable {
	public static void main(String[] args) {
		try(FileInputStream fis=new FileInputStream("myfolder/student.ser")
				;ObjectInputStream ois=new ObjectInputStream(fis)){
			Student s=(Student) ois.readObject();
			System.out.println(s);
		}catch (IOException | ClassNotFoundException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
	}
}
