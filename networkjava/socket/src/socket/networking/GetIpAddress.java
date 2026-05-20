package socket.networking;

import java.io.IOException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class GetIpAddress {
	public static void main(String[] args) throws UnknownHostException {
		try {
			InetAddress adress=InetAddress.getByName("google.com");
			InetAddress address=InetAddress.getByName("localhost");
			System.out.println("hostname "+adress.getHostName());
			System.out.println("ip address(google)"+adress.getHostAddress());
			System.out.println("ip address loccal"+ address.getHostAddress());
			
			
			boolean reachable=adress.isReachable(5000);
			System.out.println("is google is reachbale "+reachable);
		}catch (UnknownHostException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
		
	}
}
