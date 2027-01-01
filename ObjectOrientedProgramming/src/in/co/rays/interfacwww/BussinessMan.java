package in.co.rays.interfacwww;

public class BussinessMan extends Person implements SocialWorker , Richman {

	@Override
	public void party() {
		// TODO Auto-generated method stub
		
		System.out.println("party karega");
		
	}

	@Override
	public void donation() {
		// TODO Auto-generated method stub
		System.out.println("DOnation karega");
	}

	@Override
	public void earnmoney() {
		// TODO Auto-generated method stub
		System.out.println("Earnmoney karega");
		
	}

	@Override
	public void helpstoother() {
	System.out.println("help to other");
		
	}
	
	

}
