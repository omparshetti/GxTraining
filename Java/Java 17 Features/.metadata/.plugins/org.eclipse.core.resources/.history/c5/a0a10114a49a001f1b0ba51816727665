package Practice;
public final class CheckingAccount extends BankAccount {

    public CheckingAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
        	
        	// used switch 
        	// used arrow function
            balance -= switch ((int) Math.ceil(amount / 1000)) {
                case 0 -> 0;
                case 1 -> amount;
                default -> throw new IllegalStateException("Unexpected value: " + amount);
            };
        }
    }
}

