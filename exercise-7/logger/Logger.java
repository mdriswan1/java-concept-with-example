package logger;

public class Logger {

	 private static Logger log;
	 
	 public  static Logger getInstance() {
		 if(log==null) {
			log =new Logger();
			 
			return log;
		 }
		 System.out.println("already object is present");
		 return log;
	 }

	 private Logger() {
		System.out.println("object created");
	 }
	 
	 
	
}
