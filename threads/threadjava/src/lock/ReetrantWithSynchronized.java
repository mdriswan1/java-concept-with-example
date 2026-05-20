package lock;

import java.lang.reflect.Method;

class MultiLock{
	public synchronized void methodA() throws InterruptedException {
		System.out.println("Method A");
		System.out.println(Thread.currentThread().getName());
		Thread.sleep(3000);
		methodB();
	}
	public synchronized void methodB()throws InterruptedException {
		System.out.println("Method b");
		System.out.println(Thread.currentThread().getName());
		Thread.sleep(3000);
		methodC();
	}
	
	public synchronized void methodC()throws InterruptedException {
		System.out.println("Method c");
		System.out.println(Thread.currentThread().getName());
		Thread.sleep(3000);
		
	}
}

class Worker extends Thread{
	MultiLock locker;
	public  Worker(MultiLock lock) {
		this.locker=lock;
	}
	@Override
	public void run() {
		try {
			locker.methodA();
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}



class Workers extends Thread{
	MultiLock locker;
	public  Workers(MultiLock lock) {
		this.locker=lock;
	}
	@Override
	public void run() {
		try {
			locker.methodB();
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}

public class ReetrantWithSynchronized {
	public static void main(String[] args) {
		MultiLock locker=new MultiLock();
		Worker w1=new Worker(locker);
		Workers w2=new Workers(locker);
		w1.start();
		w2.start();
		
	}
}
