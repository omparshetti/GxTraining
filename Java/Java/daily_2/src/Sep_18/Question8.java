
// 8.	Write a Java program to demonstrate how a thread can produce a number, and another thread can consume it.
//		Use wait () and notify() for communication

package Sep_18;

class NotifyClass implements Runnable{

	@Override
	public synchronized void run() {
		System.out.println("This Thread 2 will be executed first");
		notify();
	}
}

public class Question8 {

	public static void main(String[] args) {
		
		NotifyClass n = new NotifyClass();
		Thread thread = new Thread(n);
		thread.start();
		
		synchronized (thread) {
			try {
				thread.wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("This Thread 1 is in waiting state");
		}
		
	}

}
