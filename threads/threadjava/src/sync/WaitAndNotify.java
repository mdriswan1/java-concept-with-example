package sync;
class Email{
	private String message;
	private boolean isMessageAvailable;
	
	public synchronized void composeMessage(String msg) {
		message=msg;
		isMessageAvailable=true;
		System.out.println("writer : message written");
		notify();
	}
	public synchronized void readMessage() throws InterruptedException {
		while(!isMessageAvailable) {
			System.out.println("Reader : waitng for the message  to be ready");
			wait();
		}
		System.out.println("reader : message received : "+message);
	}
	public synchronized void readMessageV2() throws InterruptedException {
		while(!isMessageAvailable) {
			System.out.println("Reader : waitng for the message  to be ready");
			wait();
		}
		System.out.println("reader : message received v2: "+message);
	}
}

class WriterThread extends Thread{
	Email mail;
	public WriterThread(Email mail) {
		this.mail=mail;
	}
	@Override
	public void run() {
		 
			this.mail.composeMessage("helloooooo");
			
		
	}
}

class ReaderThread extends Thread{
	Email mail;

	public ReaderThread(Email mail) {
		super();
		this.mail = mail;
	}
	@Override
	public void run() {
		try {
			mail.readMessage();
			sleep(3000);
		} catch (InterruptedException e) {
			mail.composeMessage("ths ");
		}
	}
}
	

class ReaderThreadV2 extends Thread{
	Email mail;

	public ReaderThreadV2(Email mail) {
		super();
		this.mail = mail;
	}
	@Override
	public void run() {
		try {
			mail.readMessageV2();
			sleep(3000);
		} catch (InterruptedException e) {
			mail.composeMessage("ths ");
		}
	}
}

public class WaitAndNotify {
	public static void main(String[] args) {
		Email mail=new Email();
		WriterThread w1=new WriterThread(mail);
		ReaderThread r1=new ReaderThread(mail);
		ReaderThreadV2 r2=new ReaderThreadV2(mail);
		r1.start();
		w1.start();
		r2.start();
	}
}
