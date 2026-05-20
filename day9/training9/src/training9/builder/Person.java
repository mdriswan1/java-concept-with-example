package training9.builder;

public class Person {
	private String name;
	private String email;
	private int age;
	private String proffession;
	private String hobby;
	private Person(Builder build) {
		this.age=build.age;
		this.name=build.name;
		this.email=build.email;
		this.hobby=build.hobby;
		this.proffession=build.proffession;
	
	}
	
	
	@Override
	public String toString() {
		return "Person [name=" + name + ", email=" + email + ", age=" + age + ", proffession=" + proffession
				+ ", hobby=" + hobby + "]";
	}


	public static class Builder{
		private String name;
		private String email;
		private int age;
		private String proffession;
		private String hobby;
		public Builder(String name, String email) {
			
			this.name = name;
			this.email = email;
		}
		
		
		
		
		public Builder age(int age) {
			this.age=age;
			return this;
		}
		
		public Builder proffession(String proffession) {
			this.proffession=proffession;
			return this;
		}
		
		public Builder hobby(String hobby) {
			this.hobby=hobby;
			return this;
		}
		
		public Person build() {
			return new Person(this);
		}
	}
	
}
