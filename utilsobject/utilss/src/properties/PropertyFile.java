package properties;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.LocalDate;
import java.util.Properties;

public class PropertyFile {
	public static void main(String[] args) {
		try {
			Properties props=new Properties();
			FileInputStream fis=new FileInputStream("app.properties");
			props.load(fis);
			fis.close();
			
			
			System.out.println("app name : "+props.getProperty("app.name"));
			System.out.println("versio : "+props.getProperty("app.version"));
			System.out.println("author : "+props.getProperty("app.author"));
			
			System.out.println("\nDatabase URL : "+props.getProperty("db.url"));
			System.out.println("DB userName : "+props.getProperty("db.user"));
			props.setProperty("app.version", "1.0.4");
			props.setProperty("app.lastUpdate", LocalDate.now().toString());
			
			
			FileOutputStream fos=new FileOutputStream("app.properties");
			fos.close();
			System.out.println("\nproperties updated and saved to app update.properties");
			
			
		}catch (Exception e) {
			// TODO: handle exception
//			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}
}
