package locale_i18n;

import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class WorkingWithResourceBundle {
	public static void main(String[] args) {
		Locale locale=null;
		String filename="locale_i18n.message";
		ResourceBundle rb=null;
		try (Scanner sc=new Scanner(System.in) ){
			System.out.println("enter the language you want to display");
			String language=sc.nextLine();
			if(language.equalsIgnoreCase("English")) {
				locale=Locale.US;
			}else if(language.equalsIgnoreCase("French")) {
				locale=Locale.FRANCE;
			}else if(language.equalsIgnoreCase("Japanese")) {
				locale=Locale.JAPAN;
			}else if(language.equalsIgnoreCase("tamil")){
				locale=new Locale.Builder()
						.setLanguage("ta")
						.setRegion("IN").build();
			}
			else {
				locale=Locale.getDefault();
				System.out.println(locale);
			}
			
			rb=ResourceBundle.getBundle(filename,locale);
			System.out.println("welcome "+ rb.getString("welcome"));
			System.out.println("Bye: "+rb.getString("bye"));
		}catch (Exception e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
		
	}
}
