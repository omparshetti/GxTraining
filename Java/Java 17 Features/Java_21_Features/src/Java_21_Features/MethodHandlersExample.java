package Java_21_Features;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.VarHandle;

class BankAccount{
	
	private double balance;
	
	BankAccount(double initialBalance){
		this.balance = initialBalance;
	}
	
	public void deposit(double amount) {
		balance += amount;
	}
	
	public void withdraw(double amount) {
		balance -= amount;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public static void bankName() {
		System.out.println("HDFC Bank");
	}
}

public class MethodHandlersExample {
	
	public static void main(String[] args) throws Throwable {
		MethodHandles.Lookup lookup = MethodHandles.lookup();
		
		// bank name
		MethodType bankNameType = MethodType.methodType(void.class);
		MethodHandle bankName = lookup.findStatic(BankAccount.class, "bankName", bankNameType);
		bankName.invoke();
		
		// creating a bank account instance
		MethodType constructorType = MethodType.methodType(void.class, double.class);
		MethodHandle constructor = lookup.findConstructor(BankAccount.class, constructorType);
		
		BankAccount account = (BankAccount) constructor.invoke(1000);
		
		System.out.println("Initial Balance : " + account.getBalance());
		
		// Find and invoke the deposit method
		MethodType findDeposit = MethodType.methodType(void.class, double.class);
		MethodHandle deposit = lookup.findVirtual(BankAccount.class, "deposit", findDeposit);
		deposit.invoke(account, 500);
		System.out.println(account.getBalance());
		
		// find and invoke the withdraw method
		MethodType findWithdraw = MethodType.methodType(void.class, double.class);
		MethodHandle withdraw = lookup.findVirtual(BankAccount.class, "withdraw", findWithdraw);
		withdraw.invoke(account, 1000);
		System.out.println(account.getBalance());
		
		// find and invoke getBalance method
		MethodType findGetBalance = MethodType.methodType(double.class);
		MethodHandle getBalance = lookup.findVirtual(BankAccount.class, "getBalance", findGetBalance);
		double totalBalance = (double) getBalance.invoke(account);
		System.out.println("Total Balance : "  + totalBalance);
		
		// Accessing private field using VarHandle
		MethodHandles.Lookup privateField = MethodHandles.privateLookupIn(BankAccount.class, lookup);
		VarHandle balanceField = privateField.findVarHandle(BankAccount.class, "balance", double.class);
		balanceField.set(account, 1500);
		double updatedBalance = (double) balanceField.get(account);
		System.out.println("Updated Balance : " + updatedBalance);
		
	}

	
}
