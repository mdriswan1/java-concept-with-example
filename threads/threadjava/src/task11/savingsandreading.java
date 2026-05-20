package task11;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOError;
import java.io.IOException;

public class savingsandreading {
	public static void main(String[] args) {
		try(DataOutputStream out=new DataOutputStream(new FileOutputStream("task/revenue.txt"));
				DataInputStream in=new DataInputStream(new FileInputStream("task/revenue.txt"))){
				int day=2;
				int order=20;
				double revene=24000;
				out.write(day);
				out.write(order);
				out.writeDouble(revene);
				out.flush();
				
				
				int readday=in.readInt();
				System.out.println(readday);
				System.out.println("hello");
				int readOrder=in.readInt();
				System.out.println(readOrder);
				double readRevenue=in.readDouble();
				System.out.println(in.read());
				
				
				System.out.println(readRevenue);
				System.out.println("hai");
		}catch (IOException e) {
			// TODO: handle exception
		}
	}
}
