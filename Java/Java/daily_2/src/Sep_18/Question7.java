
// 7.	 Write a java program to create a thread that prints numbers from 1 to 5

package Sep_18;

// using Thread Class
class NumbersByUsingThreadClass extends Thread {

	public void run() {
		synchronized (this) {		//using synchronized because race condition occurs as we are using i and running two different tasks
			for (int i = 1; i <= 5; i++) {
				System.out.print(i + " ");
			}
		}
		System.out.println();
	}
}

//using runnable interface
class NumbersByUsingRunnable implements Runnable {

	@Override
	public void run() {
		synchronized (this) {
			for (int i = 1; i <= 5; i++) {
				System.out.print(i + " ");
			}
			System.out.println();
		}
		
	}
}

// main method for 
public class Question7 {

	public static void main(String[] args) {

		// starting thread class
		NumbersByUsingThreadClass num = new NumbersByUsingThreadClass();
		num.start();

		// starting runnable class
		NumbersByUsingRunnable num2 = new NumbersByUsingRunnable();
		Thread thread = new Thread(num2);
		thread.start();

	}

}