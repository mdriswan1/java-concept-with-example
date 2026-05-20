package functionalprog.basic;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class GenerateOTP {
	public String getOtp() {
		int otp=(int)(Math.random()*900000)+100000;//6 digit otp
		return String.valueOf(otp);
	}
	
	public static void main(String[] args) {
		Supplier<String> getotp=()->String.valueOf((int)(Math.random()*900000)+100000);
	
		
		System.out.println(getotp.get());
		
		
		Function<String,String> upper=(a)->a.toUpperCase(); 
		System.out.println(upper.apply("hello"));
		
		Consumer<String> upper2=(s)->System.out.println(s.toUpperCase());
		
		upper2.accept("hai");
	}
}
