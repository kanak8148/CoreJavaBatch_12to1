package in.co.rays.polymorphism;

public class TestBYmethodReturnType {
	
	public static void main(String[] args) {
		Bank[] bank = new Bank[3];

	bank[0]= Bank.Bank(1);
	bank[1]= Bank.Bank(2);
	bank[2]= Bank.Bank(3);
	
	
	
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
