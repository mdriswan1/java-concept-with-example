package exception.custom;

public class InvalidAgeException extends RuntimeException{

	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -8225262767235315581L;

	public InvalidAgeException(String message) {
		super(message);
	}
}
