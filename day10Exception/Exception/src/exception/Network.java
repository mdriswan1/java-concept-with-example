package exception;
import java.util.*;
public class Network implements AutoCloseable{
	private String server;
	public void networkConnection(String server) {
		this.server=server;
		System.out.println("Connection to server "+server);
	}
	public void sendData(String data) {
		System.out.println("sending data to "+server +":"+data);
	}
	@Override
	public void close() throws Exception {
		System.out.println("closing Connection to"+server);
		
	}
	public Network(String server) {
		super();
		this.server = server;
	}
	
}
