package lock;

class Workeres implements Runnable{
	 volatile static boolean  running=true;
	@Override
	public void run() {
		System.out.println("work startede ....");
		while(running) {
			System.out.println("hai");
		}
		System.out.println("worked stoppped...");
		
	}
	public void stopRunning() {
		running=false;
	}
	
}

public class VolatileDemo {
	public static void main(String[] args) throws InterruptedException {
		Workeres work=new Workeres();
		Thread t1=new Thread(work);
		
		t1.start();
		Thread.sleep(1000);
		System.out.println("main thread : trying to stop worker..");
		work.stopRunning();
		System.out.println("main thread : stop() called .");
	}
}
