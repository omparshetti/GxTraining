
// 7.	Write a method that removes duplicate elements from a list of strings using a HashSet.
//		The method should return the list without duplicates

package Sep_16;

import java.util.Collections;
import java.util.HashSet;

public class Question7 {

	public static void main(String[] args) {
		
		HashSet<String> hashSet = new HashSet<>();
		
		// adding elements into hashset
		hashSet.add("Om");
		hashSet.add("Hi");
		hashSet.add("Hello");
		hashSet.add("Nice");
		hashSet.add("Hello");	// repeating element
		hashSet.add("Thanks");
		hashSet.add("Nice");	// repeating element
		
		System.out.println(hashSet);	// prints element without repeatation
	}

}
