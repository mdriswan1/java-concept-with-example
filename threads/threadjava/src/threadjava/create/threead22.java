package threadjava.create;
class Threead2 extends Thread{
	
	@Override
	public 
	
	void run() {
		for(int i=0;i<10;i++) {
			System.out.println(Thread.currentThread().getName()+" : "+i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	
}
public class threead22{
	public static void main(String[] args) {
		Threead2 t1=new Threead2();
		Threead2 t2=new Threead2();
		Threead2 t3=new Threead2();
	
		t1.start();
		t2.start();
		t3.start();
	}
}