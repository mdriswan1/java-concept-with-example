package assesment2.task1;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class MainClass {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String email="mdrriswan@gmail.com";
		String password="434362432";
		try(ObjectOutputStream ous=new ObjectOutputStream(new FileOutputStream("files/user.bin",true));
				ObjectInputStream ois=new ObjectInputStream(new FileInputStream("files/user.bin"))) {
			User u1=new  User(email, password);
			
			ous.writeObject(u1);
			try {
				
				User u=(User) ois.readObject();
			
				
				System.out.println(u);
				
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				System.out.println(e.getMessage());
			}
			
			
			
		}catch (InvalidEmailException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}catch (WeakPasswordException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		} catch (FileNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			System.out.println(e1.getMessage());
		}
	}
}
