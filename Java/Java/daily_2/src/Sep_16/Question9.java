
// 9.	Write a program to demonstrate the difference between HashSet and LinkedHashSet by 
//		adding elements in an unordered manner. Print the elements to show the order of insertion.

package Sep_16;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class Question9 {

	public static void main(String[] args) {
		
		// creating Hash Set
		HashSet<Integer> hashset = new HashSet<>();
		
		// adding elements to the hashset
		hashset.add(5);
		hashset.add(2);
		hashset.add(9);
		hashset.add(26);
		hashset.add(11);
		
		// creating linked Hash set
		LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<>();
		linkedHashSet.add(10);
		linkedHashSet.add(7);
		linkedHashSet.add(-4);
		linkedHashSet.add(26);
		linkedHashSet.add(99);
		
		// printing the HashSet // output would be in random order, dont maintain the insertion order
		System.out.println("Hash Set : \n"+hashset);
		
		// printing the LinkedHashSet // output would be in insertion order
		System.out.println("\nLinkedHashSet : \n"+linkedHashSet);
		
	}

}
