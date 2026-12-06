
//	Write a Java program that implements multithreading. Create two threads: one thread to print the even numbers between 1 and 20, 
//	and another thread to print the odd numbers between 1 and 20. Ensure that both threads run simultaneously.

package Final_Assessment;

class Numbers{
	
	int max = 20;
	int start = 1;
	
	// Thread runs even numbers
	public synchronized void evenNumbers() {
		
		while(start<=max) {
			if(start%2!=0) {
				try {
					wait();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
			System.out.print(start + " ");
			start++;
			notify();
		}
		
	}
	
	// Thread runs odd numbers
	public synchronized void oddNumbers() {
		while(start<max) {
			if(start%2==0) {
				try {
					wait();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
			System.out.print(start + " ");
			start++;
			notify();
		}
		
	}
}

public class Question7 {

	public static void main(String[] args) {
		
		Numbers numbers = new Numbers();
		
		// creating two threads
		Thread evenThread = new Thread(numbers::evenNumbers);
		Thread oddThread = new Thread(numbers::oddNumbers);
		
		// starting the threads
		evenThread.start();
		oddThread.start();

	}

}
