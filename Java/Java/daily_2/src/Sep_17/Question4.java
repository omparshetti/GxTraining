
// 4.	Demonstrate the usage of LinkedHashMap to maintain the insertion order of element

package Sep_17;

import java.util.LinkedHashMap;
import java.util.Map;

public class Question4 {
	
	public static void main(String[] args) {
		
		Map<String, Integer> map = new LinkedHashMap<String, Integer>();
		map.put("Hi", 2);
		map.put("Hello", 3);
		map.put("Om", 1);
		
		// LinkedHashMap maintain the insertion order of element
		for(Map.Entry<String, Integer> e : map.entrySet()) {
			System.out.println(e);
		}
	}
}
