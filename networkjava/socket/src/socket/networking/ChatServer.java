package socket.networking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class ChatServer {
	public static void main(String[] args) {
		int port=5001;
		try(ServerSocket serversocket=new ServerSocket(port)){
			System.out.println("server started .waiting for client ...");
			Socket socket =serversocket.accept();
			System.out.println("client connected");
			BufferedReader reader=new BufferedReader(new InputStreamReader(socket.getInputStream()));
			PrintWriter writer=new PrintWriter(socket.getOutputStream(),true);
			Thread serverThread=new Thread(new Runnable() {
				
				@Override
				public void run() {
					// TODO Auto-generated method stub
					try {
						String msg;
						while((msg=reader.readLine())!=null) {
							System.out.println("message from client"+msg);
						}
					}catch (IOException e) {
						// TODO: handle exception
						System.out.println("client disconnected");
					}
					
				}
			});
			serverThread.start();
			
			Thread writeThread=new Thread(new Runnable() {
				
				@Override
				public void run() {
					Scanner sc=new Scanner(System.in);
					
					
					while(true) {
						String  message=sc.nextLine();
						writer.println(message);
					}
					
				}
			});
			writeThread.start();
			
			
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println("server error "+e.getMessage());
		}
	}
}
