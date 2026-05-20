package assesment2.task3;

public class MainClass {
	public static void main(String[] args) {

		Employee e1 = new Employee("riswan", 20000);
		Object lock=new Object();
		
		 Runnable t1 = new Runnable() {
           @Override
           public void run() {
               synchronized (lock) {
                   try {
                       
                       lock.wait(); 
                       System.out.println("Tax for employee: " + e1.calulateTax());
                   } catch (InterruptedException e) {
                       e.printStackTrace();
                   }
               }
           }
       };
		
		  Runnable t2 = new Runnable() {
            @Override
            public void run() {
                synchronized (lock) {
                    e1.incrementSalary(30000);
                   
                    lock.notify(); 
                }
            }
        };
		
		Thread tt1=new Thread(t1);
		tt1.start();
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Thread tt2=new Thread(t2);
		tt2.start();
	}
}


