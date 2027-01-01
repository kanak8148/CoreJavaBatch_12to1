package in.co.rays.custom;

public class LoginException extends RuntimeException {
	
	public LoginException () {
		super("Invalid user");
	}

}
