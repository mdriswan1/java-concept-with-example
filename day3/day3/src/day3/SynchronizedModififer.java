package day3;

public class SynchronizedModififer {
	volatile int totalproductcount=10;
	
	
	public void displayproductAvailability() {
		System.out.println("current availability qty :"+totalproductcount);
	}
	
	
	public synchronized void purchaseproduct() {
		totalproductcount--;
		System.out.println("qty after update :"+totalproductcount);
	}
	
	
	public synchronized void purchase() {
		
		synchronized (this) {
			totalproductcount--;
			
		}
		System.out.println(" qty after update "+totalproductcount);
	}
	
	public void purchasee() {
		synchronized (this) {
			
		totalproductcount--;	
			
			
		}
	}
}
