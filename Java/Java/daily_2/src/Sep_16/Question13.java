
// 13.	Write a Java program to iterate over an numbers using an iterator

package Sep_16;

import java.util.ArrayList;
import java.util.Iterator;

public class Question13 {

	public static void main(String[] args) {
		
		ArrayList<Integer> numbers = new ArrayList<Integer>();
		numbers.add(5);
		numbers.add(9);
		numbers.add(2);
		numbers.add(26);
		numbers.add(11);
		
		Iterator<Integer> it = numbers.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}

	}

}
