package yield;

class YieldDemo extends Thread{
	public YieldDemo(String name) {
		super(name);
	}
	@Override
	public void run() {
		for(int i=1;i<=10;i++) {
			System.out.println(getName()+" : "+i);
			if(getName().equals("riswan")) {
				Thread.yield();
				System.out.println("thread riswan is yield");
			}
		}
	}
}



public class YieldMain {
	public static void main(String[] args) {
		YieldDemo y1=new YieldDemo("riswan");
		YieldDemo y2=new YieldDemo("mohan");
		
		y1.start();
		y2.start();
	}
}
