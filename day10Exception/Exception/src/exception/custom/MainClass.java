package exception.custom;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;



public class MainClass {
	private static final Logger logger=LogManager.getLogger(AgeValidate.class);
	public static void main(String[] args) throws InvalidException {
		
		logger.info("must should be 18 by info");
		logger.debug("must should be 18 by debug");
		AgeValidate val=new AgeValidate();
		try {
			logger.trace("starting the processing of user input for validation");
			val.registerVote("riswan", 17);
			
			
		}catch (InvalidAgeException e) {
			System.out.println(e);
			logger.trace("must should be 18 by trace");
			logger.error(e);
		}
	}
}
