package nio;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class WriteWithNio {
	public static void main(String[] args) {
		Path path= Paths.get("myfolder/nio_output.txt");
		
		String content ="hello from java nio \n"+
				"writing file using files.write() is easy and powerful";
		try {
			Files.write(path, content.getBytes());
			Files.write(path,content.getBytes(StandardCharsets.UTF_8));
			System.out.println("file written succesfully using java nio");
//			System.out.println(Files.readSymbolicLink(path));  //it will read all the content from the file
			System.out.println(Files.readString(path));
			
//			Files.readAllBytes(path);
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
		
	}
}
