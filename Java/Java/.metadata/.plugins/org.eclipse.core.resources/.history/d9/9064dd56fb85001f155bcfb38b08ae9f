/*
Question :  You are tasked with designing and implementing a Banking System that 
models different types of bank accounts and allows for basic banking operations. 
The system should be designed using core object-oriented concepts such as 
abstraction, encapsulation, interfaces, and polymorphism.

Scenario:

The system should support the following:
A BankAccount class, which defines common attributes like accountNumber and balance. 
This class should be abstract and have a method for depositing money, 
and an abstract method for withdrawing money.

The system should have two specific account types:
SavingsAccount: This account should calculate interest on the balance and add it to the account periodically.

CheckingAccount: This account allows deposits and withdrawals but does not accrue interest.

An Interest Calculation Interface: Design an interface that contains a method for calculating interest. 
Only the SavingsAccount will implement this interface.

Demonstrate the use of polymorphism by handling both types of accounts (SavingsAccount and CheckingAccount) 
using a single reference type (e.g., BankAccount). 
Perform deposit and withdrawal operations on both account types.
Steps to Implement:

 1. Design the BankAccount Abstract Class:
Define common attributes and methods (e.g., deposit(), withdraw(), getBalance()).
Ensure the balance and accountNumber fields are protected using encapsulation 
(i.e., private fields with getter and setter methods).
Include abstract methods to enforce specific behaviors for each account type.

2. Create the Interest Calculation Interface:
Define an interface that has a method for calculating interest.
Ensure that only the SavingsAccount implements this interface to calculate 
and add interest to the balance.

3. Implement the SavingsAccount and CheckingAccount Classes:
Create a SavingsAccount class that implements interest calculation 
and has specific rules for withdrawal.
Create a CheckingAccount class that only supports basic deposit and withdrawal functionality.

4. Demonstrate Polymorphism:
In your test scenario, handle both SavingsAccount and CheckingAccount instances 
using a BankAccount reference type.
Perform common operations like depositing and withdrawing money
*/


package Assesmant_9_Oct;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);

	        System.out.println("Enter account type (1 for Savings, 2 for Checking): ");
	        int accountType = sc.nextInt();

	        System.out.println("Enter account number: ");
	        String accountNumber = sc.next();

	        System.out.println("Enter initial balance: ");
	        double initialBalance = sc.nextDouble();

	        BankAccount account ;
	        
	        if (accountType == 1) {
	            System.out.println("Enter interest rate: ");
	            double interestRate = sc.nextDouble();
	            account = new SavingAccount(accountNumber, initialBalance, interestRate);
	        } else {
	            account = new CheckingAccount(accountNumber, initialBalance);
	        }

	        while (true) {
	            System.out.println("Choose operation (1 for Deposit, 2 for Withdraw, 3 to Exit): ");
	            int operation = sc.nextInt();

	            if (operation == 3) {
	                break;
	            }

	            System.out.println("Enter amount: ");
	            double amount = sc.nextDouble();

	            if (operation == 1) {
	                account.deposit(amount);
	            } else if (operation == 2) {
	                account.withdraw(amount);
	            }

	            System.out.println("Current Balance: " + account.getBalance());

	            if (account instanceof SavingAccount) {
	                ((SavingAccount) account).calculateInterest();
	                System.out.println("Balance after interest: " + account.getBalance());
	            }
	        }



	}

}
