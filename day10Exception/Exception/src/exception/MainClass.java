package exception;

public class MainClass {
	public static void main(String[] args) {
		String str="myserver";
		Network n=new Network(str);
		Myresource my=new Myresource();
		try(n;my){
			n.sendData("my data");
			my.method1();
			String muclose=null;
			System.out.println(muclose.length());
		}catch (Exception e) {
			
			System.out.println("inside catch block");
			Throwable[] suppressed=e.getSuppressed();
			System.out.println("inside catch block supperessed.length"+suppressed.length);
			if(suppressed.length>0) {
				System.err.println("supressed exception while closing resource");
				for(Throwable sup:suppressed) {
					System.err.println("- "+sup);
				}
			}
		}finally {
			System.out.println("inside finally block");
		}
	}
}
