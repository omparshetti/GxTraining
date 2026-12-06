
// 2.	Write a Java program to sort an ArrayList of integers

package Sep_16;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Question2 {

	public static void main(String[] args) {
		
		ArrayList<Integer> arraylist = new ArrayList<Integer>();
		arraylist.add(5);
		arraylist.add(9);
		arraylist.add(2);
		arraylist.add(26);
		arraylist.add(11);
		
		Collections.sort(arraylist);
		System.out.print(arraylist);
		
		// method 2
//		arraylist.stream().sorted().forEach(System.out::println);
	}

}

