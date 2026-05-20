package transport;

public class MainClass {
	public static void main(String[] args) {
		TransportFactory tt=TransportFactory.getInstance(); 
		Transport t=TransportFactory.gettransport("truck");
		t.delivery();
		
	}
}
