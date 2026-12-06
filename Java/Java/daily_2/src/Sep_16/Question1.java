
// 1.	Write a program to add 10 integer elements to an ArrayList, remove elements greater than 5, and print the remaining elements

package Sep_16;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Question1 {

	public static void main(String[] args) {
		
		ArrayList<Integer> arraylist = new ArrayList<Integer>();
		arraylist.add(5);
		arraylist.add(2);
		arraylist.add(26);
		arraylist.add(11);
		arraylist.add(1);
		arraylist.add(-14);
		arraylist.add(41);
		arraylist.add(25);
		arraylist.add(9);
		arraylist.add(7);
		
		List<Integer> newlist = arraylist.stream()
		.filter(n -> (n>5))
		
		.collect(Collectors.toList());
		
		newlist.forEach(System.out::println);
		
//		for(int i=0; i<arraylist.size();i++) {
//			if(arraylist.get(i)>5) {
//				arraylist.remove(i);
//				i=0;
//			}
//		}
		
//		System.out.println(arraylist);
	}

}
