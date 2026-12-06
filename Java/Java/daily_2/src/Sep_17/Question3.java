
// 3.	Write a program to demonstrate how to iterate over key-value pairs in a Map

package Sep_17;

import java.util.HashMap;
import java.util.Map;

public class Question3 {

	public static void main(String[] args) {

		Map<String, Integer> map = new HashMap<String, Integer>();
		map.put("Om", 1);
		map.put("Hi", 2);
		map.put("Hello", 3);

		// iterate over the key-value pair
		for (Map.Entry<String, Integer> e : map.entrySet()) {
			System.out.println(e);
		}
		
		// prints in the form of array
		System.out.println(map.entrySet());
		
	}

}
