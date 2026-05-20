package exception.chaning;


import java.io.FileReader;
import java.io.IOException;

public class Voterverfication {
		FileReader reader=null;
	public Voterverfication ()throws IOException{
		reader=new FileReader("confiq.txt");
	}
	public void registeration(String name,int age) throws Myexception {
		if(age <18) {
			throw new Myexception("age must should be 18");
		}
		System.out.println("successfully register");
	}
}
