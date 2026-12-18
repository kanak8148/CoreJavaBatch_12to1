package in.co.rays.string;
//superparent objectclass
public class Heapandliteral {
	public static void main(String[] args) {
		
		
		String str = "abc";
		String str1 = "abcd";
		
		
	//	System.out.println(str==str1);
		
		String str3 = new String("abc");
		String str4 = new String("abc");
		
		//System.out.println(str3==str4);
		System.out.println(str3.equals(str4));
		
	}

}
