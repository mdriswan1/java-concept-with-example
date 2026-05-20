package example;

import java.util.concurrent.locks.Lock;

public class DeadLocksDemo {
	public static final Object lock1 = new Object();
	public static final Object lock2 = new Object();

	public static void main(String[] args) {

		Thread t1 = new Thread() {
			public void run() {
				Thread.currentThread().setName("mythread1");
				synchronized (lock1) {
					System.out.println("thread 1 acquired lock1");
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						System.out.println(e.getMessage());
					}
					System.out.println("thread 1 trying to acquire lock2");
					synchronized (lock2) {
						System.out.println("thread 1 acquired lock2");
					}
				}
			};
		};

		Thread t2 = new Thread() {
			public void run() {
				Thread.currentThread().setName("mythread2");
				synchronized (lock2) {
					System.out.println("thread 1 acquired lock1");
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						System.out.println(e.getMessage());
					}
					System.out.println("thread 2 trying to acquire lock1");
					synchronized (lock1) {
						System.out.println("thread 2 acquired lock1");
					}
				}
			};
		};
		t1.start();
		t2.start();
	}
}
