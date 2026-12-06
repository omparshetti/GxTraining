
// 12.	Implement a simple multithreaded program where two threads print numbers alternately

package Sep_18;

class AlternatePrint {
	int num = 1;

	public synchronized void one() {
		while (true) {
			if (num == 2) {
				try {
					Thread.sleep(500);
					wait();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			}
			System.out.print(num + " ");
			num = 2;
			notify();
		}

	}

	public synchronized void two() {
		while (true) {
			if (num == 1) {
				try {
					Thread.sleep(500);
					wait();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			}
			System.out.print(num + " ");
			num = 1;
			notify();
		}

	}
}

public class Question12 {

	public static void main(String[] args) {

		AlternatePrint ap = new AlternatePrint();

		Thread thread1 = new Thread(ap::one);
		Thread thread2 = new Thread(ap::two);

		thread1.start();
		thread2.start();

	}

}
