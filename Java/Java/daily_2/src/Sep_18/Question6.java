
// 6.	write a java program to pause a thread for a specific amount of time

package Sep_18;

class NumbersPrint implements Runnable {

	@Override
	public void run() {

		for (int i = 1; i <= 10; i++) {
			try {
				System.out.print(i + " ");
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}

public class Question6 {

	public static void main(String[] args) {

		NumbersPrint num = new NumbersPrint();
		Thread thread = new Thread(num);
		thread.start();

	}

}
