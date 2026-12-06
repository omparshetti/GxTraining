package Practice;

// BankAccount is Sealed class with SavingsAccount and CheckingAccount.This restricts subclassing, and only theses classes can extend BankAccount 
public sealed abstract class BankAccount permits SavingsAccount, CheckingAccount {
    private final String accountNumber;
    protected double balance;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String accountNumber() {
        return accountNumber;
    }

    public double balance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public abstract void withdraw(double amount);
}
