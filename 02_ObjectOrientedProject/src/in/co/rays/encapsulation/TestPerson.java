package in.co.rays.encapsulation;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestPerson {
	public static void main(String[] args) throws ParseException {

		Person p = new Person();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		p.setName("radha");

		p.setAddress("indore");
		p.setDob(sdf.parse("2000-09-9"));
		
		
		System.out.println(p.getName());
		System.out.println(p.getAddress());
		System.out.println(p.getDob());

	}

}
