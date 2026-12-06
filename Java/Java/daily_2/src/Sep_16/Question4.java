
// 4.	Write a Java program to merge two ArrayLists into one

package Sep_16;

import java.util.ArrayList;

public class Question4 {

	public static void main(String[] args) {
		
		ArrayList<String> firstList = new ArrayList<>();
		ArrayList<String> secondList = new ArrayList<>();
		
		// adding elements to the first list
		firstList.add("one");
		firstList.add("two");
		firstList.add("three");
		
		// adding elements to the second list
		secondList.add("four");
		secondList.add("five");

		// adding second list to the first list
		firstList.addAll(secondList);
		
		System.out.println(firstList);
	}

}
