package example;

public class WorkerThread extends Thread{
	Counter counter;
	public WorkerThread(Counter cntr) {
		this.counter=cntr;
		
	}
	@Override
	public void run() {
		for(int i=1;i<=1000;i++) {
			if(this.counter.count==2000) {
				Thread.interrupted();
			}
			counter.increment();
		}
	}
	
	public static void main(String[] args) {
		Counter c=new Counter();
		WorkerThread w1=new WorkerThread(c);
		WorkerThread w2=new WorkerThread(c);
		w1.start();
		w2.start();
		try {
			w1.join();
			w2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println(w1.counter.count);
		System.out.println(w2.counter.count);
	}
}
