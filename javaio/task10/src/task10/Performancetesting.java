package task10;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

public class Performancetesting {
	public static void main(String[] args) {
		try(FileOutputStream fs=new FileOutputStream("Picture/large.txt");
				BufferedOutputStream bfs=new BufferedOutputStream(fs);
				FileInputStream ins=new FileInputStream("Picture/large.txt");
				BufferedInputStream bns=new BufferedInputStream(ins)){
			bfs.write("hi i am riswan".getBytes());
			bfs.flush();
		byte[] readByte=	bns.readAllBytes();
		System.out.println(Arrays.toString(readByte));
			
			
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
	}
}
