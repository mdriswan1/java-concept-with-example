package javaio.file;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;

public class ReadingFileData {
	public static void main(String[] args) {
		try (
			FileInputStream fis=new FileInputStream("Myfolder/myimage.jpg");){
			FileOutputStream fos=new FileOutputStream("Myfolder/newimage.jpg");

			FileReader fr=new FileReader("Myfolder/Myfiles.txt");
			BufferedReader br=new BufferedReader(fr);
			String r=br.readLine();
			
			System.out.println(r);
			
			
			
			
			
			fos.close();
		}catch(IOException e) {
			System.out.println(e.getMessage());
		}
	}
}
