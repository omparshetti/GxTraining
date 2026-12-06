
// 9.	Write a program that demonstrates how to navigate through a TreeMap using headMap, tailMap, and subMap operations.

package Sep_17;

import java.util.TreeMap;

public class Question9 {

	public static void main(String[] args) {
		
		TreeMap<Integer, String> treeMap = new TreeMap<Integer, String>();
		
		treeMap.put(3, "Three");
		treeMap.put(1, "One");
		treeMap.put(2, "Two");
		
		// submap, first index includes in output but no the last index 
		System.out.println(treeMap.subMap(2, 3));
		
		// prints all the keys upto that key
		System.out.println(treeMap.headMap(2));
		
		//prints all the keys from index to end
		System.out.println(treeMap.tailMap(2));

	}

}
