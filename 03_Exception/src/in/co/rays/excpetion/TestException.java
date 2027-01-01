package in.co.rays.excpetion;

public class TestException {
	
	public static void main(String[] args) {
		
		try {
			int a = 5; 
			int b = 0;
			
			System.out.println(a/b);
			
		} catch (Exception e) {
			e.printStackTrace();
		System.out.println(e.getMessage());
		}
		finally {
			System.out.println("always exicute");
		}
	

}
}