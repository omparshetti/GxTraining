
// 13.	Write a program that demonstrates the use of the Callable interface 
//		to return the sum of numbers in an array using multiple threads

package Sep_18;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

// callable interface
class CallableArray implements Callable{

	@Override
	public Object call() throws Exception {
		// TODO Auto-generated method stub
		int[] num = {1,2,3,4,5};
		
		int sum=0;
		for(int i=0; i<num.length; i++) {
			sum=sum+num[i];
		}
		return sum;
	}
	
}

public class Question13 {

	public static void main(String[] args) {

	// creating object of the callable interface
		CallableArray caller = new CallableArray();
		
		// creating future task so that we can make the thread of the call function
		FutureTask<Integer> futuretask = new FutureTask<>(caller);
		
		// creating thread
		Thread thread = new Thread(futuretask);
		thread.start();
		
		try {
			
			// storing the object from the callable 
			Object sum =  caller.call();
			System.out.println(sum);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
