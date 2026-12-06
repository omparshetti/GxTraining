
//	Write a Java program that demonstrates the use of ArrayList and HashSet to store a collection of student names.
//	Ensure that duplicate names are not stored in the HashSet. Perform the following operations:
//	Add names to both collections.
//	Display the size of each collection.
//	Sort and display the ArrayList contents.


package Final_Assessment;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Question2 {

	public static void main(String[] args) {

		// defining ArrayList
		List<String> arraylist = new ArrayList<String>();
		
		// adding values to the arraylist
		arraylist.add("Om");
		arraylist.add("Rushikesh");
		arraylist.add("Vinayak");
		arraylist.add("Dharmaraj");
		arraylist.add("Soham");
		
		// printing the size of arraylist
		System.out.println("Size of Arraylist : " + arraylist.size());
		
		//sorting and displaying the arraylist
		arraylist.sort(null);
		System.out.println("Sorted Arraylist : " + arraylist);
		
		// HashSet
		HashSet<String> hashset = new HashSet<String>();
		
		// adding values to the hashset
		hashset.add("Om");
		hashset.add("Rushikesh");
		hashset.add("Vinayak");
		hashset.add("Dharmaraj");
		hashset.add("Soham");
		hashset.add("Prathmenh");
		
		// printing the size of hashset
		System.out.println("\nSize of hashset : " + hashset.size());

	}

}
