package functionalprog.basic;

import java.util.function.Function;

public class UncheckedException {
	public static void main(String[] args) {
		Function<String, Integer> parseInt=s->Integer.parseInt(s);
		
		try {
			System.out.println(parseInt.apply("123"));
			System.out.println(parseInt.apply("abc"));
		}catch (NumberFormatException e) {
			System.out.println("error while parsing the data");
			// TODO: handle exception
		}
	}
}
