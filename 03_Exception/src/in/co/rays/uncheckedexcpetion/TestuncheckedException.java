package in.co.rays.uncheckedexcpetion;

public class TestuncheckedException {
	
	public static void main(String[] args) {
		
		try {
			dad();
		}catch (Exception e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
		}
		
	}

	private static void dad() {
		// TODO Auto-generated method stub
		mom();
		
		
	}

	private static void mom() {
		// TODO Auto-generated method stub
		son();
	}

	private static void son() {
		// TODO Auto-generated method stub
		
		throw new RuntimeException("make mistake ");
		
	}
	
	

}
