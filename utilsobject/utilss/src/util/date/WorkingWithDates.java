package util.date;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class WorkingWithDates {
	public static void main(String[] args) {
		Date currentDate = new Date();
		System.out.println("current and date & time " + currentDate);
		System.out.println("\nyear : "+currentDate.getYear());
		System.out.println("Month : "+currentDate.getMonth());
		System.out.println("day :"+currentDate.getDay());
		
		
		SimpleDateFormat sdf1=new SimpleDateFormat("dd/mm/yyyy");
		SimpleDateFormat  sdf2=new SimpleDateFormat("EEEE,MMMM dd yyyy");
		SimpleDateFormat sdf3=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		
		
		System.out.println(sdf1.format(currentDate));
		System.out.println(sdf2.format(currentDate));
		
		System.out.println(sdf3.format(currentDate));
		
		
		Calendar cal=Calendar.getInstance();
	
		cal.setTime(currentDate);
		System.out.println(cal);
		System.out.println("\nYear :"+cal.get(Calendar.YEAR));
		System.out.println("month :"+cal.get(Calendar.MONTH));
		System.out.println("day :"+cal.get(Calendar.DATE));
		
		
		
		
		//add days
		cal.add(Calendar.DATE,5);
		Date dateplus5=cal.getTime();
		System.out.println("\n date +5 days:"+sdf1.format(dateplus5));
		//add months
		
		cal.setTime(currentDate);
		cal.add(Calendar.MONTH, 2);
		Date dateplusmonth=cal.getTime();
		System.out.println(dateplusmonth);
		
		
		Date biethDate=new Date(2002,10,13);
		
		
		Calendar cal2=Calendar.getInstance();
		cal2.set(Calendar.YEAR, biethDate.getYear());
		cal2.set(Calendar.MONTH, biethDate.getMonth());
		cal2.set(Calendar.DATE,biethDate.getDate());
		Calendar currenCal=Calendar.getInstance();
		
		cal.setTime(currentDate);
		
		int year=	currenCal.get(Calendar.YEAR)-cal2.get(Calendar.YEAR);
		
		System.out.println("age "+year);
		
		
		long diffINMills=currentDate.getTime()-biethDate.getTime();
		long diffInDays=diffINMills/(1000*60*60*24);
		System.out.println(diffInDays);
		
		
		
		
		int compareValue=currentDate.compareTo(biethDate);
		System.out.println("compareVlaue =="+compareValue);
		if(compareValue>0) {
			System.out.println(sdf1.format(dateplus5)+"is after current date");
		}else if(compareValue<0) {
			System.out.println(sdf1.format(dateplus5)+"is before current date");
		}else if(compareValue==0){
			System.out.println(sdf1.format(dateplus5)+"is same as the current date");
		}
	}
}
