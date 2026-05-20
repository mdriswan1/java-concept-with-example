package assesment2.task2;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileLogWriter extends Thread implements LogWriter{

	
	@Override
	public void writeLog(String message) {
		try(BufferedWriter bw=new BufferedWriter(new FileWriter("files/log.txt",true))){
			
			bw.write(message);
			bw.newLine();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	 public FileLogWriter() {
		// TODO Auto-generated constructor stub
	}
	 @Override
	public synchronized void run() {
		 synchronized (this) {
			
			 Scanner sc=new  Scanner(System.in);
			 String message=sc.nextLine();
			writeLog(message);
		}
		 
	}
	 
}
