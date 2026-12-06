package Assesmant_9_Oct;

//BankAccount Abstract Class
public abstract class BankAccount {
	
	private String accountNumber;
	private double balance;
	
	public BankAccount(String accountNumber, double balance) {
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
	
	public String getAccountNumer() {
		return accountNumber;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void deposit(double amount) {
		if(amount>0) {
			balance += amount;
		}
		else {
			System.out.println("Enter Amount greater that 0!");
		}
	}
	
	
	public void withdraw(double amount) {
		if(amount<=balance && amount>0) {
			balance -= amount;
		}
		else {
			System.out.println("Insufficient Account Balance!");
		}
	}


}
