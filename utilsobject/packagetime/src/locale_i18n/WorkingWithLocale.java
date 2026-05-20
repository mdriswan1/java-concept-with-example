package locale_i18n;

import java.text.DateFormat;
import java.text.NumberFormat;
import java.util.Date;
import java.util.Locale;

public class WorkingWithLocale {
	public static void main(String[] args) {
		Locale[] locales= {
			Locale.US,
			Locale.UK,
			Locale.FRANCE,
			Locale.JAPAN,
			Locale.GERMANY,
			new Locale.Builder()
			.setLanguage("en")
			.setRegion("IN")
			.build()
			
		};
		
		
		double amount=123345.67;
		Date today=new Date();
		for(Locale locale:locales) {
			System.out.println("\n=== locale: "+locale.getDisplayName()+" ====");
			DateFormat df=DateFormat.getDateInstance(DateFormat.LONG,locale);
			
			
			NumberFormat nf=NumberFormat.getNumberInstance(locale);
			System.out.println("number: "+nf.format(amount));
			
			NumberFormat cf=NumberFormat.getCurrencyInstance(locale);
			System.out.println("currency : "+cf.format(amount));
		}
	}
}
