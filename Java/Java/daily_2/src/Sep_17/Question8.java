
// 8.	Write a program to demonstrate the difference between HashMap and LinkedHashMap in terms of insertion order

package Sep_17;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Question8 {

	public static void main(String[] args) {
		
		Map<Integer, String> hashMap = new HashMap<Integer, String>();
		Map<Integer, String> linkedHashMap = new LinkedHashMap<Integer, String>();
		
		hashMap.put(3, "Three");
		hashMap.put(1, "One");
		hashMap.put(2, "Two");
		
		linkedHashMap.put(3, "Three");
		linkedHashMap.put(1, "One");
		linkedHashMap.put(2, "Two");
		
		// Hash Map sorts the keys
		System.out.println(hashMap);
		
		// linkedHashMap maintains the insertion order
		System.out.println(linkedHashMap);
		
	}

}
