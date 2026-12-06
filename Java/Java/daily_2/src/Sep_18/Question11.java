
// 11.	How can you create a thread that repeatedly prints "Hello" every second and another thread that prints "World" every two seconds?

package Sep_18;

class HelloTimer implements Runnable {

	@Override
	public void run() {
		while (true) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.print(" Hello ");
		}
	}
}

class WorldTimer implements Runnable {

	@Override
	public void run() {
		while (true) {
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.print(" World ");
		}
	}
}

public class Question11 {

	public static void main(String[] args) {

		HelloTimer hello = new HelloTimer();
		WorldTimer world = new WorldTimer();

		Thread thread1 = new Thread(hello);
		Thread thread2 = new Thread(world);

		thread1.start();
		thread2.start();

	}

}
