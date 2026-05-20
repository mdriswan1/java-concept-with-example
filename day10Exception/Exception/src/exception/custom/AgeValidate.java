package exception.custom;

import org.apache.logging.log4j.Logger;

public class AgeValidate {
	
	public void registerVote(String name,int age) {
		if(age<18) {
			throw new InvalidAgeException(name +" voter age must should be 18");
		}
		System.out.println("voter register succesfully "+name);
	}
}
