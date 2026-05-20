package training.day6;

public final  class B extends A {
	public B(int a) {
		super(a);
		// TODO Auto-generated constructor stub
	}

	@Override
	public B getInfo() {
		// TODO Auto-generated method stub
		System.out.println("child class");
		return this;
	}
}
