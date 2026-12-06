package Oct_3;

class Sample implements Runnable{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("Ttttttttttttttttttttttttttttttttttttttttttttttttt");
	}
	
}

public class SampleThread {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread().getName());
		
		Sample sample = new Sample();
		sample.run();
		
//		Thread t1 = new Thread(sample);
//		t1.start();
		
		System.out.println(Thread.currentThread().getName());
		
	}

}
