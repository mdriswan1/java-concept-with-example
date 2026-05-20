package serialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializeStudent {
	public static void main(String[] args) {
		Student s=new Student("riswan12", 1, "riswan", 52);
		
		try(ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("myfolder/student.ser"))){
			oos.writeObject(s);
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
	}
}
