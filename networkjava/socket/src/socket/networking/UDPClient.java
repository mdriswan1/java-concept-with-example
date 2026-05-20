package socket.networking;

import java.io.DataInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.Socket;

public class UDPClient {
	public static void main(String[] args) {
		String message="hai this is client";
		int port=5000;
		try {
			DatagramSocket socket=new DatagramSocket();
			byte[] data=message.getBytes();
			InetAddress address=InetAddress.getByName("localhost");
			DatagramPacket packet=new DatagramPacket(data,data.length,address, port);
			socket.send(packet);
			System.out.println("message sent to server");
 		}catch (Exception e) {
			// TODO: handle exception
		}
	}
}
