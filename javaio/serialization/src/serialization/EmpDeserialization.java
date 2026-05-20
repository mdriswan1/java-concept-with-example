package serialization;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

public class EmpDeserialization{
	public static void main(String[] args) {
		try(FileInputStream ins=new FileInputStream("myfolder/emp.ser");
				ObjectInputStream ois=new ObjectInputStream(ins)){
				Employee emp=(Employee) ois.readObject();
		}catch (IOException| ClassNotFoundException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
	}
}
