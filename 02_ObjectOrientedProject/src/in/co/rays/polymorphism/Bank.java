package in.co.rays.polymorphism;

public class Bank {

	public double intrestRate() {
		return 11.00;
	}

	public String getBank() {
		return "RBI";
	}

	public static Bank Bank(int num) {
		if (num == 1) {
			return new AxisBank();
		}
		if (num == 2) {
			return new SBIBank();
		}
		if (num == 3) {
			return new ICICBank();
		}
		return new Bank();
	}

}
