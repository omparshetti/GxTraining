
// 2.	How does Priority Queue ensure elements are in natural order, and how can we retrieve the highest priority element

package Sep_17;

import java.util.Comparator;
import java.util.PriorityQueue;

public class Question2 {

	public static void main(String[] args) {
		
		PriorityQueue<Integer> pq = new PriorityQueue<Integer>();
		
		pq.offer(4);
		pq.offer(1);
		pq.offer(3);
		pq.offer(5);
		pq.offer(2);
		

		// How does Priority Queue ensure elements are in natural order
		System.out.println(pq);
		
		// retrieve the highest priority element

		System.out.println(pq.poll());

	}

}
