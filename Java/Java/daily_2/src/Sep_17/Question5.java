
// 5.	Write a program that demonstrates how TreeMap stores elements in a sorted order

package Sep_17;

import java.util.Map;
import java.util.TreeMap;

public class Question5 {

	public static void main(String[] args) {
		
		Map<Integer, String> map = new TreeMap<Integer, String>();
		
		// TreeMap sorts on the basis of keys
		map.put(3, "Three");
		map.put(1, "One");
		map.put(2, "Two");
		
		for(Map.Entry<Integer, String> e : map.entrySet()) {
			System.out.println(e);
		}
	}

}
