package in.co.rays.checkedexception;

public class TestCheckedException {

	public static void main(String[] args) {

		try {
			dad();
		} catch (Exception e) { // TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("always exicute");
		}

	}

	private static void dad() throws Exception {
		// TODO Auto-generated method stub
		mom();

	}

	private static void mom() throws Exception {
		// TODO Auto-generated method stub
		son();

	}

	private static void son() throws Exception {
		// TODO Auto-generated method stub
		throw new Exception("make a mistake");

	}

}
