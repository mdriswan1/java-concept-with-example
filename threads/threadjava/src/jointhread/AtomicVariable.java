package jointhread;

import java.util.concurrent.atomic.AtomicInteger;

class WorkerThread extends Thread{
	private volatile AtomicInteger counter;

	public WorkerThread(AtomicInteger counter) {
		super();
		this.counter = counter;
	}
	@Override
	public void run() {
		for(int i=1;i<=1000;i++) {
			counter.incrementAndGet();
		
		}
		System.out.println(counter);
	}
}
public class AtomicVariable {
	public static void main(String[] args) {
		AtomicInteger counter=new AtomicInteger(0);
		WorkerThread w1=new WorkerThread(counter);
		WorkerThread w2=new WorkerThread(counter);
		w1.start();
		w2.start();
		
	}
}
