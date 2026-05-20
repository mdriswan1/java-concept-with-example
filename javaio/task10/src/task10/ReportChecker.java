package task10;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ReportChecker {
	public static void main(String[] args) {
		File f = new File("Reports");
		File[] listOfFile=f.listFiles();
		for(File file:listOfFile) {
			System.out.println("file name "+file.getName());
			System.out.println("file size "+file.length());
			
			System.out.println("absolute path "+file.getAbsolutePath());
			System.out.println("writable "+file.canWrite());
			System.out.println("readable  "+file.canRead());
			
			
		}
		
	}
}
