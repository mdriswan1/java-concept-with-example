package training.day6;

public sealed class A permits B,C{
	
	public A(int a) {
		
		this.a = a;
	}
	int a;
	public A getInfo() {
		return this;
		
	}

	
}
