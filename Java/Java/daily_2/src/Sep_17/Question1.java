
// 1.	Write a program to demonstrate Deque operations such as adding elements at both ends and removing them

package Sep_17;

import java.util.ArrayDeque;
import java.util.Deque;

public class Question1 {

	public static void main(String[] args) {

		Deque<Integer> deque = new ArrayDeque<Integer>();
		System.out.println(deque.offerFirst(1) + " " + deque);
		System.out.println(deque.offerLast(2) + " " + deque);
		System.out.println(deque.pollFirst());
		System.out.println(deque.pollLast());
		
		System.out.println(deque);
	}

}
