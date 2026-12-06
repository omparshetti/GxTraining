
// 10.	Create a SortedSet of integers, add 10 random integers, 
//		and then print the smallest and largest elements from the set.

package Sep_16;

import java.util.TreeSet;

public class Question10 {

	public static void main(String[] args) {
		
		// created a Treeset which sorts the insertion elements
		TreeSet<Integer> set = new TreeSet<>();
		
		// adding elements to the treeset in random order
		set.add(5);
		set.add(2);
		set.add(6);
		set.add(9);
		set.add(8);
		set.add(3);
		set.add(1);
		set.add(7);
		set.add(4);
		set.add(0);
		
		// printing the smallest and largest element in the set
		System.out.println("Smallest Element in the set : " + set.first());
		System.out.println("Largest Element in the set : " + set.last());

	}

}
