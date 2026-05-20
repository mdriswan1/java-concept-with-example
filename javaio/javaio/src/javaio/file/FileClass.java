package javaio.file;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FileClass {
	public static void main(String[] args) {
		File file=new File("data/sample.txt");
		System.out.println("==== File information ===");
		System.out.println("name: "+file.getName());
		System.out.println("absoulte path: "+file.getAbsolutePath());
		
		System.out.println("is file: "+file.isFile());
		System.out.println("is directory: "+file.isDirectory());
		
		System.out.println("length (): "+file.length());
		
		long lastModified=file.lastModified();
		String readableDate=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date(lastModified));
		System.out.println("lastModified(): "+readableDate);
	}
}
