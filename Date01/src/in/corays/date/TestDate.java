package in.corays.date;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestDate {
	public static void main(String[] args) throws ParseException {
		
		Date d = new Date();
		
		System.out.println(d);
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
	String today=sdf.format(d);
	System.out.println(today);
	
	
	String dob = "2005-09-03";
	
	System.out.println(sdf.parse(dob));
		
	}

}
