package javaio.file;

import java.io.FileOutputStream;
import java.io.IOException;

public class WriteingToFile {
	public static void main(String[] args) {
		try {
		FileOutputStream fos=new FileOutputStream("Myfolder/MyApp.txt");
		String str="i am writing this content to a file from java program";
		byte[] ByteStr=str.getBytes();
		fos.write(ByteStr);
		fos.close();
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println("Exception while proccessing the file writing");
		}
	}
}
