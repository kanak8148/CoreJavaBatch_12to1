package in.co.rays.polymorphism;

public class TestMethodargument {
	public static void main(String[] args) {

		Bank[] bank = new Bank[3];

		bank[0] = new AxisBank();
		bank[1] = new ICICBank();
		bank[2] = new SBIBank();

		homeLoanEnquiry(bank);

	}

	private static void homeLoanEnquiry(Bank[] bank) {
		for (int i = 0; i < bank.length; i++) {
			System.out.println(bank[i].getBank());
			System.out.println(bank[i].intrestRate());
			System.out.println("-------------------");
		
	}

	
}}