package in.co.rays.encapsulation;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestPerson {
	public static void main(String[] args) throws ParseException {

		Person ps = new Person();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		ps.setName("Kapil");
		ps.setAddress("Indore");
		ps.setDob(sdf.parse("2005-5-03"));

		System.out.println("Name of user=" + ps.getName());
		System.out.println("Name of user=" + ps.getAddress());
		System.out.println(sdf.format(ps.getDob()));

	}
}