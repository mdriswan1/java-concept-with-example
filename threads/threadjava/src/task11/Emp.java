package task11;

import java.io.FileInputStream;

import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;


public class Emp implements Serializable{
	private int id;
	private String name;
	private double sal;
	private String address;

	public Emp(int id, String name, double sal) {
		super();
		this.id = id;
		this.name = name;
		this.sal = sal;
	}

	public static void main(String[] args) {

		
		try(ObjectInputStream op=new ObjectInputStream(new FileInputStream("task/emp1.bin"))
				){
		try {
			Emp e2=(Emp)	op.readObject();
		} catch (ClassNotFoundException | NotSerializableException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
			
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}

	}
}
