package Oct_3;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Bank{

	int balance = 1000;
	private final Lock demo = new ReentrantLock();
	
	public  void run(int amount) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.out.println(Thread.currentThread().getName());
		
		boolean isLockAcquired = false;
		
		while(!isLockAcquired) {
			
		
		try {
			isLockAcquired = demo.tryLock();
			if (isLockAcquired) {
				if (balance >= amount) {

					System.out.println(Thread.currentThread().getName() + " withdraing amount " + amount);
					balance -= amount;
					System.out.println("Remaining balance : " + balance);
							
			} else {

					System.out.println("Insufficient balance");

			}
			} else {
				System.out.println(Thread.currentThread().getName() + " is waiting");
				Thread.sleep(500);
			}
		
		} finally {
			if (isLockAcquired) {
				demo.unlock();
			}
			
		}
		
		}
		
	}
	
}

public class BankAccount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Bank bank = new Bank();
		
		Thread t1 = new Thread(() -> {
			try {
				bank.run(600);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}, "Thread 1");
        Thread t2 = new Thread(() -> {
			try {
				bank.run(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}, "Thread 2");
 
        
        t1.start();
        t2.start();
		

		
	}

}
