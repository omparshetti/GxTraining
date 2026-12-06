
// 10.	Demonstrate how to use ArrayDeque to implement a stack in Java. Use (pop,peek,push).

package Sep_17;

import java.util.ArrayDeque;

public class Question10 {

	public static void main(String[] args) {

		ArrayDeque<Integer> adq = new ArrayDeque<Integer>();
		
		// pushing data into the ArrayDeque 
		adq.push(2);
		adq.push(4);
		adq.push(1);
		adq.push(5);
		adq.push(3);
		
		// seeing the top element using the peak
		System.out.println(adq.peek());
		
		// removing data from the ArrayDeque
		adq.pop();
		adq.pop();
		adq.pop();
		
		// works as a stack on the basis of First in First out
		System.out.println(adq);

	}

}
