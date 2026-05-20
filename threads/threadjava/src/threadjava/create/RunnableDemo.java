package threadjava.create;

class OnlineStore {
	public void showProduct() {
		System.out.println("showing the product list");
	}
}

class UserSession extends OnlineStore implements Runnable {

	String name;
	
	public UserSession(String name) {
		this.name=name;
	}

	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName());
		showProduct();

	}

}

public class RunnableDemo {
	public static void main(String[] args) {
		UserSession u1=new UserSession("riswan");
		UserSession u2=new UserSession("renganathan");
		UserSession u3=new UserSession("hussain");
		UserSession u4=new UserSession("mohan");
		
		
		
		Thread t1=new Thread(u1);
		Thread t2=new Thread(u1);
		Thread t3=new Thread(u3);
		Thread t4=new Thread(u4);
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		
	}
}
