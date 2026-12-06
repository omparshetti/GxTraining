
// 10.	Write a Java program where two threads each increment a shared counter 1000 times.
//		Ensure the counter's final value is 2000 by using synchronization

package Sep_18;

class IncrementCount {
	int count = 0;
	int i=0;
	public synchronized void firstIncrement() {

		while (i < 1000) {
			count++;
			i++;
		}
	}

	public synchronized void secondIncrement() {

		while (i>=1000 && i<=2000) {
			count++;
			i++;
		}
		System.out.println(--count);
	}
}

public class Question10 {

	public static void main(String[] args) {
		
		IncrementCount ic = new IncrementCount();
		
		Thread thread1 = new Thread(ic::firstIncrement);
		Thread thread2 = new Thread(ic::secondIncrement);

		thread1.start();
		thread2.start();
				
	}
}

