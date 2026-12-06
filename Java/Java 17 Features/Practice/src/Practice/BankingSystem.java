package Practice;

public class BankingSystem {
    public static void main(String[] args) {
    	
        // Using Text Blocks 
        String accountSummary = """
                Account Summary:
                Savings Account Balance: %.2f
                Checking Account Balance: %.2f
                """;
        
        BankAccount savings = new SavingsAccount("SA123", 1000.0, 0.05);
        BankAccount checking = new CheckingAccount("CA456", 2000.0);

        savings.deposit(500.0);
        savings.withdraw(200.0);

        checking.deposit(1000.0);
        checking.withdraw(500.0);

        if (savings instanceof SavingsAccount) {
            ((SavingsAccount) savings).calculateInterest();
        }

        System.out.printf(accountSummary, savings.balance(), checking.balance());
    }
}
