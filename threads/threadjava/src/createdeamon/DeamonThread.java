package createdeamon;
class LogWriterThreads extends Thread{
	public LogWriterThreads() {
		setDaemon(true);
	}
	
	@Override
	public void run() {
		while(true) {
			System.out.println("background log writing ");
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}

class UserThread extends Thread{
	public UserThread(String userName) {
		super(userName);
	}
	
	
	@Override
	public void run() {
		System.out.println(getName()+" is broswing the store...");
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			System.out.println(getName()+" finish shopping");
		}
	}
}



public class DeamonThread{
	public static void main(String[] args) {
		UserThread u1=new UserThread("riswan");
		LogWriterThreads l1=new LogWriterThreads();
		u1.start();
		l1.start();
	}
}
