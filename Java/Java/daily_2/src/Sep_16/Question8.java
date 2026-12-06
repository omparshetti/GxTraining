
// 8.	Given two sets of integers, write a function to find the union and intersection of both sets using HashSet

package Sep_16;

import java.util.HashSet;

public class Question8 {

	public static void main(String[] args) {

		HashSet<Integer> hashset1 = new HashSet<>();
		HashSet<Integer> hashset2 = new HashSet<>();

		// adding elements to the first hashset
		hashset1.add(5);
		hashset1.add(2);
		hashset1.add(9);
		hashset1.add(26);
		hashset1.add(11);
		hashset1.add(18);
		hashset1.add(7);

		// adding elements to the second hashset
		hashset2.add(80);
		hashset2.add(26); // repeating element
		hashset2.add(11); // repeating element
		hashset2.add(39);
		hashset2.add(100);

		// union of two sets
		hashset1.addAll(hashset2);
		System.out.print("Union of two sets : \n" + hashset1);

		
		// intersection of two sets
		// for running the intersection between two set, comment out the union of two sets first
		HashSet<Integer> hashset3 = new HashSet<>();

		for (Integer eachone : hashset1) {
			for (Integer eachtwo : hashset2) {
				if (eachone.equals(eachtwo)) {
					hashset3.add(eachone);
				}
			}
		}
		
		System.out.println("\n\nIntersection of two sets : \n" + hashset3);
	}

}
