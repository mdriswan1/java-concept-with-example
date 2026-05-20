package javaio.datastreams;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class WritePrimitiveData {
	public static void main(String[] args) {
		String filename="Myfolder/info.bin";
//		String name="riswan";
//		int age=25;
//		float height=5.85f;
//		String address="chennai";
		try(
				FileInputStream fi=new FileInputStream(filename);
				DataInputStream dis=new DataInputStream(fi) ){
			
			
		System.out.println(dis.readUTF());
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
	}
}
