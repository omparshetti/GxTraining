
// 6.	How does the performance of HashMap and TreeMap differ when retrieving elements?

package Sep_17;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Question6 {

	public static void main(String[] args) {
	
		Map<Integer, String> hashMap = new HashMap<Integer, String>();
		Map<Integer, String> treeMap = new TreeMap<Integer, String>();
		
		// adding elements to the hashmap

		hashMap.put(1, "One");
		hashMap.put(3, "Three");
		hashMap.put(null, "Two");
		
		// adding elements to the treemap
		treeMap.put(3, "Three");
		treeMap.put(1, "One");
		
		try {
			treeMap.put(null, "Two");
		} catch(NullPointerException e){
			System.out.println("TreeMap Cannot have Null Key");
		}
		
		
		
		// retrieving data from hashmap // hashMap can have a single null value
		for(Map.Entry<Integer, String> e : hashMap.entrySet()) {
			System.out.println(e);
		}
		
		// treemap cannot have null value thus throws exception
		
		for(Map.Entry<Integer, String> e : treeMap.entrySet()){
			System.out.println(e);
		}
		
		

	}

}
