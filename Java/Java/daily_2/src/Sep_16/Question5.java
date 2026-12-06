
// 5.	Given a LinkedList of strings, write a function to reverse the elements and print the reversed list.

package Sep_16;

import java.util.LinkedList;

public class Question5 {
	
	public static void main(String[] args) {
		
		LinkedList<String> list = new LinkedList<>();
		list.add("Om");
		list.add("Parshetti");
		list.add("Hi");
		list.add("Hello");

		System.out.println(list.reversed());
		
	}
}
