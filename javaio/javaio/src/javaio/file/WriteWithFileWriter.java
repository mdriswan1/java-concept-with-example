package javaio.file;

import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class WriteWithFileWriter {
	public static void main(String[] args) {
		try {
			FileWriter fw=new FileWriter("Myfolder/Myfiles.txt",true);
			BufferedWriter bw=new BufferedWriter(fw);
			bw.newLine();
			bw.write("renganathan");
			bw.close();
			System.out.println("created");
			
			
			
			
		}catch (Exception e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
	}
}
