package in.co.rays.interfacwww;

public class TestBussinesMan {
	public static void main(String[] args) {
		
		Richman r = new BussinessMan();
		
		r.donation();
		r.party();
		r.earnmoney();
		
		SocialWorker s = new BussinessMan();
		
	s.helpstoother();
	
	
	BussinessMan m = new BussinessMan();
	m.donation();
	m.earnmoney();
	m.helpstoother();
		
	}

}
