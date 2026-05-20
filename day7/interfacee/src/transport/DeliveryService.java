package transport;

public class DeliveryService implements PaymentProcessor{
	public Transport getTransport(String type) {
		return TransportFactory.gettransport(type);
	}
	public class Deliverytrackers{
		public void getdeliveryStatus() {
			System.out.println("product delivered");
		}
	}
	@Override
	public void processPayment(String type) {
		
		
	}
	
}
