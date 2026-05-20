package day3;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class TraisentModiffer implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -7414815776147021510L;
	String email="riswan@gmail.com";
	transient String password="r123";
	public static void main(String[] args) {
		TraisentModiffer logindata=new TraisentModiffer();
		try(ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream("C:\\Users\\Vastpro-6\\Desktop\\trainig\\day3\\userData.txt"))){
			out.writeObject(logindata);
			
		}catch(IOException e) {
			e.printStackTrace();
		}
		
		try(ObjectInputStream in=new ObjectInputStream(new FileInputStream("C:\\Users\\Vastpro-6\\Desktop\\trainig\\day3\\userData.txt"))){
			
			logindata=(TraisentModiffer) in.readObject();
			System.out.println("successfully not login");
			System.out.println(logindata.password);
			System.out.println(logindata.email);
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
