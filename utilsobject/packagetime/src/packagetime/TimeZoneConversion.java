package packagetime;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;

public class TimeZoneConversion {
	public static void main(String[] args) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss z");
		ZonedDateTime indiaTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
		System.out.println("India TIme : " + indiaTime.format(formatter));

		ZonedDateTime la_time = ZonedDateTime.now(ZoneId.of("America/Los_Angeles"));
		System.out.println("Los Angeles time : " + la_time.format(formatter));

		System.out.println("zone== " + la_time.getZone());
		System.out.println("display Name== " + la_time.getZone().getDisplayName(TextStyle.FULL, Locale.ENGLISH));
		System.out.println("dayLightsavings==" + la_time.getZone().getRules().isDaylightSavings(la_time.toInstant()));
	}
}
