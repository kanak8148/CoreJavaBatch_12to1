package in.co.rays.set;

import java.util.SortedSet;
import java.util.TreeSet;

//SortedSet is order set in asc
//does not contain null value
//does not contain duplicate value
public class TestSortedSet {
	public static void main(String[] args) {

		SortedSet s = new TreeSet();
 
		s.add('c');
		s.add('u');
		s.add('a');
		s.add('h');
	//s.add("null");
	

		System.out.println(s);

	}
}
