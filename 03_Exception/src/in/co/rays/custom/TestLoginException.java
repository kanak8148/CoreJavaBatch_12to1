package in.co.rays.custom;

public class TestLoginException {
	
	public static void main(String[] args) {
		
		String login = "abc@gmail.com";
		
	try {
		
		if(login=="admin@gmail.com") {
			System.out.println("user found");
		}else {
			throw new LoginException();
		}
		
		
	} catch (Exception e) {
		// TODO: handle exception
		System.out.println(e.getMessage());
	//	e.printStackTrace();
	}
	}

}
