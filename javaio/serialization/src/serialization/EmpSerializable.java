package serialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class EmpSerializable {
	public static void main(String[] args) {
		try(ObjectOutputStream obs=new ObjectOutputStream(new FileOutputStream("myfolder/emp2.ser"))){
			Employee e=new Employee(1, "riswan");
			obs.writeObject(obs);
			System.out.println("object serializable successfully");
		}catch (Exception e) {
			// TODO: handle exception
		System.out.println(e.getMessage());
		e.printStackTrace();
			
		}
	}
}
