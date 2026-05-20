package socket.networking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {
	public static void main(String[] args) {
		String ServerAddress="localhost";
		int port=5001;
		try {
			Socket socket=new Socket(ServerAddress,port);
			BufferedReader reader=new BufferedReader(new InputStreamReader(socket.getInputStream()));
			PrintWriter writer=new PrintWriter(socket.getOutputStream(),true);
			Thread ClientThread=new Thread(new Runnable() {
				
				@Override
				public void run() {
					// TODO Auto-generated method stub
					try {
						String msg;
						while((msg=reader.readLine())!=null) {
							System.out.println("message from server "+msg);
						}
					}catch (IOException e) {
						// TODO: handle exception
						System.out.println("client disconnected"+e.getMessage());
					}
					
				}
			});
			ClientThread.start();
			
			Thread writeThread2=new Thread(new Runnable() {
				
				@Override
				public void run() {
					Scanner sc=new Scanner(System.in);
					
					while(true) {
						String  message=sc.nextLine();
						writer.println(message);
					}
					
				}
			});
			writeThread2.start();
			
		}catch (IOException e) {
			// TODO: handle exception
		}		
	
	}
}
