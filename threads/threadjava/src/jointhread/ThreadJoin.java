package jointhread;

class DataProcessing extends Thread {
	@Override
	public void run() {
		for(int i=0;i<1000;i++) {
			System.out.println(i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}


public class ThreadJoin {
	public static void generateReport() {
		System.out.println("this method generates the report");
	}
	public static void main(String[] args) {
		DataProcessing datathread=new DataProcessing();
		
		datathread.start();
		
		try {
//			datathread.join();
			datathread.join(5);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		generateReport();
	}
}
