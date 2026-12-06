
// 14.	Write a Java program to remove all elements from an ArrayList 
//		that are greater than a specified value

package Sep_16;

import java.util.ArrayList;
import java.util.Comparator;

public class Question14 {

	public static void main(String[] args) {

		ArrayList<Integer> numbers = new ArrayList<Integer>();
		numbers.add(5);
		numbers.add(9);
		numbers.add(26);
		numbers.add(11);
		numbers.add(80);
		numbers.add(13);
		numbers.add(2);
		numbers.add(24);
		numbers.add(48);
		numbers.add(-10);
		
		numbers.stream()
		.sorted(Comparator.comparing(n2 -> n2>10))
		.forEach(System.out::println); 
		
		// store elements which are greater than 15
		ArrayList<Integer> elements = new ArrayList<>();
		
		for(int i=0; i<numbers.size(); i++) {
			if(numbers.get(i)>15) {
				elements.add(numbers.get(i));
			}
		}
		
		numbers.removeAll(elements);
		System.out.println(numbers);
	}

}
