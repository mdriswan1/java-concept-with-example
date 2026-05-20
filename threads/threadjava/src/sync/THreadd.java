package sync;
class one extends Thread{
	@Override
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println(Thread.currentThread().getName()+" :"+i);
		}
	}
}
public class THreadd {
	static void callthread(one o) {
		o.start();
	}
	
	public static void main(String[] args) {
		one o=new one();
		one a=new one();
		o.start();
		
	}
}
