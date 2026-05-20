package task.task5;

public class PaymentDriver {
	public static void main(String[] args) {
		Payment p1=new Payment(1, 30000, "upi", "done");
		Payment p2=new Payment(p1);
		p1.setPayment_mode("atm");
		System.out.println(p1);
		System.out.println(p2);
	}
}
