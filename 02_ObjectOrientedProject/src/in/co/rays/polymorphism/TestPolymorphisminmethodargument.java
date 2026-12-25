package in.co.rays.polymorphism;

public class TestPolymorphisminmethodargument {
	
	public static void main(String[] args) {
		
		

		Bank[] bank = new Bank[3];

		bank[0] = new AxisBank();
		bank[1] = new ICICBank();
		bank[2] = new SBIBank();
		
		
		homeloanenquiry(bank);
		
	}

	private static void homeloanenquiry(Bank[] bank) {
		// TODO Auto-generated method stub
		
		for(int i = 0 ;i < bank.length; i++) {
			System.out.println(bank[i].getBank());
			System.out.println(bank[i].intrestRate());
			System.out.println("-------------------");
		}
		
	}

}
