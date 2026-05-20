package threadjava.create;

class OnlineStores {
	public void showProduct() {
		System.out.println("showing the product list");
	}
}

class UserSessions extends OnlineStore {

	String name;

	public UserSessions(String name) {
		this.name = name;
	}

}

public class Annonymus {

	public static Runnable method1() {
		return new Runnable() {

			@Override
			public void run() {
				
				UserSessions u1 = new UserSessions("riswan");
				for(int i=0;i<10;i++) {
					System.out.println(Thread.currentThread().getName()+" :"+i);
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}

			}
		};
	}

	public static Runnable method12() {
		return new Runnable() {

			@Override
			public void run() {
				
				UserSessions u1 = new UserSessions("mohan");
				for(int i=0;i<=10;i++) {
					System.out.println(Thread.currentThread().getName()+" :"+i);
					
					try {
						Thread.sleep(3000);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}

			}
		};
	}

	public static void main(String[] args) {

		Thread t1 = new Thread(method1());
		Thread t2 = new Thread(method12());

		t1.start();
		t2.start();

	}
}
