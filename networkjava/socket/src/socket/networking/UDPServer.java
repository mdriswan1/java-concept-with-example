package socket.networking;

import java.net.DatagramPacket;
import java.net.DatagramSocket;


public class UDPServer {
	public static void main(String[] args) {
		int port=5000;
		try(DatagramSocket socket=new DatagramSocket(port)){
			System.out.println("udp server is running waiting for client");
			byte[] buffer=new byte[1024];
			DatagramPacket packet=new DatagramPacket(buffer, buffer.length);
			socket.receive(packet);
			String message=new String(packet.getData(),0,packet.getLength());
			System.out.println("received message "+message);
		}catch (Exception e) {
			// TODO: handle exception
			System.out.println("error in serer :"+e.getMessage());
		}
	}
}
