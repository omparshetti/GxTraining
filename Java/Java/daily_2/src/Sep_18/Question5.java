
// 5.	Write a simple Java program where two threads print "Hello" and "World" alternately

package Sep_18;

class HelloWorld {
	
	int start = 1;
	int end = 20;
	
	public synchronized void hello() {
		
		while(start<=end) {
			
			if(start%2==0) {
				try {
					wait();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			System.out.print("Hello");
			start++;
			notify();
		}
	}
	
	public synchronized void world() {
		
		while(start<=end) {
			if(start%2!=0) {
				try {
					wait();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
			System.out.print(" World! ");
			start++;
			notify();
		}
	}
}

public class Question5 {

	public static void main(String[] args) {
		
		HelloWorld hw = new HelloWorld();
		
		Thread thread1 = new Thread(hw::hello);
		Thread thread2 = new Thread(hw::world);
		
		thread1.start();
		thread2.start();
	}
}
