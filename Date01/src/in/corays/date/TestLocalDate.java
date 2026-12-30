package in.corays.date;

import java.time.LocalDate;

public class TestLocalDate {
	
	public static void main(String[] args) {
		
		LocalDate today = LocalDate.now();
		
		System.out.println(today);
		
		LocalDate dob = LocalDate.of(2005, 7, 8);
		System.out.println(dob);
		
		System.out.println(dob.getDayOfMonth());
		System.out.println(dob.getDayOfYear());
		System.out.println(dob.getMonth());
		
	}

}
