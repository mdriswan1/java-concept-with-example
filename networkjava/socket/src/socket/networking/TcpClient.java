package socket.networking;

import java.io.IOException;
import java.net.Socket;

public class TcpClient {
	public static void main(String[] args) {
		String ServerAddress="localhost";
		int port=5001;
		try(Socket socket =new Socket(ServerAddress,port)){
			System.out.println("connected to server" 
					+socket.getInetAddress().getHostAddress());
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println("client error "+e.getMessage());
		}
	}
}
