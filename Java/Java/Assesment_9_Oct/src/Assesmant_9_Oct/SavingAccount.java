package Assesmant_9_Oct;

public class SavingAccount extends BankAccount implements InterestCalculation{

	private double interestRate;
	
	public SavingAccount(String accountNumber, double balance, double interestRate) {
		super(accountNumber, balance);
		this.interestRate = interestRate;
		
	}

	@Override
	public void calculateInterest() {
		
		double interest = getBalance() * (interestRate/100);
		deposit(interest);
	}


}
