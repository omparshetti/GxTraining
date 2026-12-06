package java17Features;

import java.util.ArrayList;
import java.util.Collections;
import java.util.TreeMap;

interface Operation {
	int operation(int a, int b);
}

public class LambdaExampleOne {

	public static void main(String[] args) {

		ArrayList<Integer> arrayList = new ArrayList<Integer>();

		arrayList.add(3);
		arrayList.add(4);
		arrayList.add(5);
		arrayList.add(6);
		arrayList.add(7);

		// here lambda is used for printing the values
//		arrayList.forEach(System.out::println);  
		arrayList.forEach(n -> System.out.print(n + " "));
		System.out.println();

		// printing even numbers
		arrayList.forEach(n -> {
			if (n % 2 == 0) {
				System.out.print(n + " ");
			}
		});

		// adding two integers by using functional interface and lambda expression
		Operation addition = (a, b) -> a + b;
		System.out.println("\n" + addition.operation(4, 5));

		// second way - make the method in the interface as void and execute it
//		Operation addition = (a, b) -> System.out.println(a + b);
//		addition.operation(4, 5);

//		----------------------------------------------------------------------------------------
		
		// Using lambda expression in place of comparator object for defining our own
		// sorting in collections.

		ArrayList<Integer> arrayList2 = new ArrayList<Integer>();
		arrayList2.add(40);
		arrayList2.add(20);
		arrayList2.add(30);
		arrayList2.add(50);
		arrayList2.add(10);

		// return 1 if the 1st object is greater than 2nd, returns -1 if 1st is less
		// than 2nd, else 0
		Collections.sort(arrayList2, (a, b) -> (a > b) ? 1 : (a < b) ? -1 : 0);
		System.out.println(arrayList2);

		// sorting in reverse order
		Collections.sort(arrayList2, (a, b) -> (a > b) ? -1 : (a < b) ? 1 : 0);
		System.out.println(arrayList2);

		// sorting the TreeMap
		TreeMap<Integer, String> treeMap = new TreeMap<Integer, String>((o1, o2) -> (o1 > o2) ? 1 : (o1 < o2) ? -1 : 0);
		treeMap.put(3, "Three");
		treeMap.put(5, "Five");
		treeMap.put(2, "Two");
		treeMap.put(4, "Four");
		treeMap.put(1, "One");

		System.out.println(treeMap);

		// method 2 ( inbuilt method for the comparator i.e compareTo
		TreeMap<Integer, String> treeMap2 = new TreeMap<Integer, String>((o1, o2) -> o1.compareTo(o2));
		treeMap2.put(3, "Three");
		treeMap2.put(5, "Five");
		treeMap2.put(2, "Two");
		treeMap2.put(4, "Four");
		treeMap2.put(1, "One");

		System.out.println(treeMap); // 1 2 3 4 5
		
		// if we take o2.compareTo(o1) then the sorting will be in descending form
		
//		----------------------------------------------------------------------------------------
		

	}

}
