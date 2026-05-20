package example;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class SemaphoreDemo {
	public static void main(String[] args) {
		Semaphore semaphore=new Semaphore(3,true);
		for(int i=0;i<10;i++) {
			new Thread(new Mythread(semaphore)).start();
		}
	}
}

class Mythread implements Runnable{
	private final Semaphore semaphore;

	public Mythread(Semaphore semaphore) {
		super();
		this.semaphore = semaphore;
	}
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		try {
			if(semaphore.tryAcquire(1,TimeUnit.SECONDS)) {
				System.out.println("hai");
				System.out.println(Thread.currentThread().getName());
				Thread.sleep(1000);
				System.out.println(Thread.currentThread().getName()+"has finished");
			}else {
				System.out.println(Thread.currentThread().getName()+"not permission");
			}
		}catch (InterruptedException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}finally {
			semaphore.release();
		}
		
	}
}
