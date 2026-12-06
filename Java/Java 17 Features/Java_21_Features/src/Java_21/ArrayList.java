package Java_21;

import java.util.SequencedSet;
import java.util.TreeSet;

public class ArrayList {

	public static void main(String[] args) {
		
		ArrayList list = new ArrayList();
	
	
//		list.removeFirst();
		System.out.println(list);
		
//		Deque<Integer> deque = new ArrayDeque<Integer>(null);
//		deque.add(2);
//		deque.add(4);
//		System.out.println(deque.peekFirst());
		
		SequencedSet<Integer> set = new TreeSet<Integer>();
		set.add(3);
		set.add(2);
		set.add(1);
		
		System.out.println(set);
		System.out.println(set.reversed());
		set.removeLast();
		System.out.println(set);

	}

}
