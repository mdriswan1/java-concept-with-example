package socket.networking;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class TcpServer {
	public static void main(String[] args) {
		int port=5000;
		try(ServerSocket serversocket =new ServerSocket(port)){
			System.out.println("server started waiting for client connection");
			
			
			Socket Clientscoket=serversocket.accept();
			System.out.println("client connected "+Clientscoket.getInetAddress().getHostAddress());
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
	}
}
