package Practice;

public final class SavingsAccount extends BankAccount implements InterestCalculation {
    private final InterestRate interestRate;

    public SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = new InterestRate(interestRate);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    @Override
    public void calculateInterest() {
        double interest = balance() * interestRate.rate();
        deposit(interest);
    }
}

