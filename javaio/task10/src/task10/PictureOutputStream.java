package task10;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class PictureOutputStream {
	public static void main(String[] args) {
		try(FileInputStream fi=new FileInputStream("Picture/myimage.jpg");
				FileOutputStream fo=new FileOutputStream("Picture/profilePicture.bin")){
				int x=0;
				while((x=fi.read())!=-1) {
					fo.write(x);
				}
				
		}catch(IOException e) {
			System.out.println(e.getMessage());
		}
	}
}
