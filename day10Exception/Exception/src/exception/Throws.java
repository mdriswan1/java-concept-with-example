package exception;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Throws {
	public static void loadfile() {
		try {
			FileReader reader=new FileReader("data.txt");
		}catch (FileNotFoundException e) {
			// TODO: handle exception
			System.out.println("file not found exception");
		}
		
	}
	public static void main(String[] args) {
		loadfile();
	}
}
