package task;

public class ConfigManager {
	private String url;
	private String port;
	private String environment;
	
	private static ConfigManager instance;

	
	public static ConfigManager getInstance(String url,String port,String enviornment) {
		if(instance ==null) {
			instance=new ConfigManager(url, port, enviornment);
			return instance;
		}
		System.out.println("already object is present");
		return instance;
	}


	private ConfigManager(String url, String port, String environment) {
		System.out.println("object created");
		this.url = url;
		this.port = port;
		this.environment = environment;
	}


	@Override
	public String toString() {
		return "ConfigManager [url=" + url + ", port=" + port + ", environment=" + environment + "]";
	}
	
	
	
}
