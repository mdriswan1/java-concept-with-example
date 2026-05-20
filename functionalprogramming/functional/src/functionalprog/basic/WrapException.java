package functionalprog.basic;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.function.Predicate;

public class WrapException {
	public static void main(String[] args) {
//		Predicate<String> fileExists=filename->{
//			try {
//				return Files.exists(Path.of(filename));
//			}catch (Exception e) {
//				// TODO: handle exception
//				e.printStackTrace();
//				return false;
//			}
//		};
//		
//		Boolean flag=fileExists.test("data.txt");
//		
//		Predicate<String> isdirectory=dirName->{
//			try {
//				return Files.isDirectory(Path.of(dirName));
//				
//			}catch (Exception e) {
//				// TODO: handle exception
//				return false;
//			}
//		};
		
		
		Predicate<String> fileExist2=wrap(fileName->Files.exists(Path.of(fileName)));
		System.out.println(fileExist2.test("data.txt"));
		Predicate<String > isdirectory =wrap(dirName->Files.exists(Path.of(dirName)));
		System.out.println(isdirectory.test("myfolder"));
		
		
		
		
	}
	
	public static Predicate<String> wrap(Predicate<String> predicate){
		return (input)->{
			try {
				return predicate.test(input);
			}catch(Exception e) {
				throw new RuntimeException(e);
			}
		};
	}
}
