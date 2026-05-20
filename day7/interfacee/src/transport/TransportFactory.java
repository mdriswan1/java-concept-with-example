package transport;

public class TransportFactory {
	
	
	private static TransportFactory tp;
	
	
	 private TransportFactory (){
		System.out.println("object created");
	}
	 
	 
	public static TransportFactory getInstance() {
		if(tp==null) {
			return tp=new TransportFactory();
		}
		System.out.println("already object created");
		return tp;
	}
	
	public static Transport gettransport(String type) {
		if(type.equalsIgnoreCase("truck")){
			Truck t=new Truck();
			return t;
		}else if(type.equalsIgnoreCase("aircargo")) {
			Aircargo a=new Aircargo();
			return a;
		}else if(type.equalsIgnoreCase("ship")) {
			Ship s=new Ship();
			return s;
		}
		return null;
	}
}
