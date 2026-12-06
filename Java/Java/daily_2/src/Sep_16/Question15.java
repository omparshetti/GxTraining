
//15.	Write a Java program to  merge two ArrayList objects and remove duplicates
//		while maintaining the original insertion order

package Sep_16;

import java.util.ArrayList;

public class Question15 {

	public static void main(String[] args) {

		ArrayList<Integer> numbers = new ArrayList<Integer>();
		numbers.add(5);
		numbers.add(9);
		numbers.add(2);
		numbers.add(26);
		numbers.add(11);
		
		ArrayList<Integer> numbers2 = new ArrayList<Integer>();
		numbers2.add(80);
		numbers2.add(26);	// repeating element
		numbers2.add(72);
		numbers2.add(11);	// repeating element
		numbers2.add(-10);

		for(int i=0; i<numbers.size(); i++) {
			for(int j=0; j<numbers2.size(); j++) {
				if(numbers.get(i)==numbers2.get(j)) {
					numbers2.remove(j);
				}
			}
		}
		
		numbers.addAll(numbers2);
		System.out.println(numbers);
	}

}
