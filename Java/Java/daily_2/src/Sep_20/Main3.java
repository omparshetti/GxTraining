package Sep_20;

public class Main3 {

	public static void main(String[] args)
	{
//		Runnable basic = ()->{};
//
//		// Instantiating two thread classes
//		Thread thread1 = new Thread(basic);
//		Thread thread2 = new Thread(basic);
//
//		// Running two threads for the same task
//		thread1.start();
//		thread2.start();
		for(int i = 0; i<=4;i++) {
			for(int j=4; j>=i ; j--) {
				System.out.print("*" + " ");
			}
			System.out.println();
		}
	}
}
