package javaio.file;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

public class WriteUsingBufferedStream {
	public static void main(String[] args) {
		try(FileOutputStream fos=new FileOutputStream("Buffer/write.txt");	BufferedOutputStream bof=new BufferedOutputStream(fos);FileInputStream f=new FileInputStream("Buffer/write.txt");BufferedInputStream bis=new BufferedInputStream(f)){
			int x=0;
			bof.write("hi this is riswan".getBytes());
			bof.flush();
		byte[]	b=bis.readAllBytes();
		for(byte biss:b) {
			System.out.print((char)biss);
		}
		System.out.println(Arrays.toString(b));
			
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
	
	}
}
