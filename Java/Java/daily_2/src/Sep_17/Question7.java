
// 7.	Write a program that uses a PriorityQueue to sort integers in descending order using a custom comparator

package Sep_17;

import java.util.Comparator;
import java.util.PriorityQueue;

public class Question7 {

	public static void main(String[] args) {
		
		PriorityQueue<Integer> pq = new PriorityQueue<Integer>(Comparator.reverseOrder());
		
		pq.offer(3);
		pq.offer(1);
		pq.offer(5);
		pq.offer(2);
		pq.offer(4);
		
		for(Integer e : pq) {
			System.out.print(e + " ");
		}
		
	}

}
