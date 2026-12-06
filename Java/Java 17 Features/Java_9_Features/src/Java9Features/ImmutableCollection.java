package Java9Features;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ImmutableCollection {
	public static void main(String[] args) {

		// normal list
		List<String> myList = new ArrayList<>();

		myList.add("Apple");
		myList.add("Banana");
		myList.add("Cherry");
		// You can keep adding more elements here

		System.out.println(myList); // Prints: [Apple, Banana, Cherry]

		// Immutable List - cannot be updated
		List<Integer> newList = List.of(2, 4, 6, 3, 2);
//		newList.add(8); // gives error 
		
		// set.of
		// map.of
		// copyof
		// tounmodified*()
		
		// Immutable Set
        Set<String> immutableSet = Set.of("X", "Y", "Z");
        System.out.println("Immutable Set: " + immutableSet);

        // Immutable Map
        Map<String, Integer> immutableMap = Map.of("One", 1, "Two", 2);
        System.out.println("Immutable Map: " + immutableMap);
	}
}
