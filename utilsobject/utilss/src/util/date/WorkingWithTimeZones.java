package util.date;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class WorkingWithTimeZones {
	public static void main(String[] args) {
		String []zones= {
				"Asia/Kolkata",
				"America/New_York",
				"America/Los_Angeles",
				"Europe/London",
				"Australia/Sydney"
		};
		
		SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss z");
		Date currentDate=new Date();
		for(String zoneid :zones) {
			TimeZone tz=TimeZone.getTimeZone(zoneid);
			sdf.setTimeZone(tz);
			System.out.println("\n\n=== Time Zone "+zoneid+" ===");
			System.out.println("ID: "+tz.getID());
			System.out.println("display Name :"+tz.getDisplayName());
			System.out.println("raw offset :"+tz.getRawOffset());
			System.out.println("uses Dst : "+tz.useDaylightTime());
			System.out.println("current Time "+sdf.format(currentDate));
			
		}
	}
}
