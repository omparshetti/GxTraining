
// 4.	Write to java program to create, start and stop a thread?

package Sep_18;

class ThreadExample implements Runnable{

	@Override
	public void run() {
		
		for(int i=1; i<=5; i++) {
			System.out.println(i);
		}
	}
}

public class Question4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// created a thread
		ThreadExample ex = new ThreadExample();
		Thread thread = new Thread(ex);
		
		// starting a thread
		thread.start();
		
		// stopping the thread
		thread.stop();
	}

}
