package in.co.rays.serilization;

import java.io.Serializable;

//Serializable is marker interfaces
public class Account implements Serializable {

	public String accountNo;
	public double balance;
	public transient  int pin;

	public Account(String a, double b, int d) {
		this.accountNo = a;
		this.balance = b;
		this.pin = d;

	}

	public String toString() {
		return "accountNO: " + accountNo + " balance: " + balance + "pin:" + pin;
	}

}
