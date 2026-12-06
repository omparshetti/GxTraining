package Java9Features;

import java.util.List;
import java.util.stream.Stream;

public class StreamAPI_Improvements {

	public static void main(String[] args) {

		List<Integer> list = List.of(1, 2, 30, 4, 5, 6, 7, 2, 9, 0);

		// takeWhile() - takes all the values until the predicate returns false
		// prints until 30, at 30 condition fails
		list.stream().takeWhile(i -> i <= 5).forEach(System.out::print);

		System.out.println();
		// dropWhile() - throw away all the values at the start until the predicate returns true 
		// drop until 2, then prints the remaining elements.
		list.stream().dropWhile(i -> i <= 5).forEach(i -> System.out.print(i));
		
		System.out.println();

		// iterate() - has hasNext predicate as a parameter which stops the loop once hasNext predicate returns false.
		Stream.iterate(3, i -> i <= 5, i -> i + 1).forEach(i -> System.out.print(i+", "));
		
		//ofNullable - we can create a single-element stream that wraps a value if not null, or is an empty stream otherwise.
		Stream <String> stream = Stream.ofNullable("Ramesh");
        System.out.println(stream.count());

        stream = Stream.ofNullable(null);
        System.out.println(stream.count());
		
	}

}
