package Nov_7;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public class PreallocatedHashMap {
	
	public static void main(String[] args) {
		
		// Method 1 : using the new constructor with a specified initial capacity
		Map<Integer, String> preAllocatedHashMap = new HashMap<>(10);
		preAllocatedHashMap.put(1, "One");
		preAllocatedHashMap.put(2, "Two");
		preAllocatedHashMap.put(3, "Three");
		
		// Method 2 : for preAllocatedhashMap size
		Map<Integer, String> preAllocatedHashMap2 = Map.ofEntries(
				Map.entry(3, "Three"),
				Map.entry(2, "Two"),
				Map.entry(1, "One")
		);
		
		System.out.println(preAllocatedHashMap);
		System.out.println(preAllocatedHashMap2);
		
		// Identity HashMap - can contains duplicate keys but prints only the value of the first key which is added to the map
		IdentityHashMap<Integer, String> identityHashMap = new IdentityHashMap<Integer, String>();
		identityHashMap.put(5, "FiveDouuuuuuuuuuu");
		identityHashMap.put(new Integer(5), "Fifty");
		System.out.println(identityHashMap.size());
		System.out.println(identityHashMap.get(5));
		
		
		
		
	}

}
