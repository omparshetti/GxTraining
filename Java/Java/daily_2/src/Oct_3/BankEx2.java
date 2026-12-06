package Oct_3;

class BankAccount2 implements Runnable{

	private int balance = 1000;
	private int withdraw;
	
//	public BankAccount2(int withdraw) {
//		// TODO Auto-generated constructor stub
//		this.withdraw = withdraw;
//	}
//	
	public synchronized void withdraw(int withdraw) {
		// TODO Auto-generated method stub
		
		synchronized (this) {
			System.out.println(Thread.currentThread().getName());
			
			if (balance >= withdraw) {
				
				System.out.println(Thread.currentThread().getName() + " withdraing amount " + withdraw);
				balance -= withdraw;
				System.out.println("Remaining balance : " + balance);
			
				
			} else {
				
				System.out.println("Insufficient balance");
				
			}	
		}
		
		
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		withdraw(balance);
	}
	
}

public class BankEx2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		BankAccount2 bank = new BankAccount2();
		bank.withdraw(600);
		Thread t1 = new Thread(bank, "Thread 1");
		
//		t1.join();
		
		BankAccount2 bank2 = new BankAccount2();
		bank2.withdraw(500);
		Thread t2 = new Thread(bank2, "Thread 2");
//		t2.join();
		
		t1.start();
		t1.join();
		
		t2.start();
		t2.join();
		
		

	}

}
