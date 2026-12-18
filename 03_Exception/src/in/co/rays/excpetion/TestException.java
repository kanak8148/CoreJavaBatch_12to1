package in.co.rays.excpetion;

public class TestException {
	
	public static void main(String[] args) {
		
	
	int  a = 10 ;
	int b = 0;
	try {
		
		int c = a/b;
		System.out.println(c);
	} catch (Exception e) {
		System.out.println(e.getMessage());
		// TODO: handle exception
	}
	

}
}