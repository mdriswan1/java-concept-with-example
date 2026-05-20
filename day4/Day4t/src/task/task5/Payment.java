package task.task5;

public class Payment {
	private int payment_id;
	private double amount;
	private String payment_mode;
	private String status;
	public int getPayment_id() {
		return payment_id;
	}
	public void setPayment_id(int payment_id) {
		this.payment_id = payment_id;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getPayment_mode() {
		return payment_mode;
	}
	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Payment(int payment_id, double amount, String payment_mode, String status) {
		super();
		this.payment_id = payment_id;
		this.amount = amount;
		this.payment_mode = payment_mode;
		this.status = status;
	}
	public Payment(Payment payment) {
		this.amount=payment.amount;
		this.payment_id = payment.payment_id;
		this.payment_mode =payment.payment_mode;
		this.status =payment. status;
		
	}
	@Override
	public String toString() {
		return "Payment [payment_id=" + payment_id + ", amount=" + amount + ", payment_mode=" + payment_mode
				+ ", status=" + status + "]";
	}
	
}
