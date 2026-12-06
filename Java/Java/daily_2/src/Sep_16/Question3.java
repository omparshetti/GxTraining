
// 3.	Write a Java program to check if a HashSet contains a specific element

package Sep_16;

import java.util.HashSet;

public class Question3 {

	public static void main(String[] args) {

		HashSet<Integer> hashset = new HashSet<>();
		hashset.add(5);
		hashset.add(2);
		hashset.add(9);
		hashset.add(26);
		hashset.add(11);

		if(hashset.contains(11)) {
			System.out.println("Element 11 is Present");
		}
		else {
			System.out.println("Element 11 is not Present");
		}
	}

}
