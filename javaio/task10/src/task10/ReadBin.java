package task10;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class ReadBin {
	public static void main(String[] args) {
		try (FileInputStream fis=new FileInputStream("Picture/profilePicture.bin") ){
				byte[] binByte=fis.readAllBytes();
				for(int i=0;i<10;i++) {
					System.out.printf("%2x ",binByte[i]);
				}
		}catch (IOException e) {
			System.out.println(e.getMessage());
			// TODO: handle exception
		}
	}
}
