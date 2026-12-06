package com.endava.dec8;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class DivisibleBy2and3 {

	public static void main(String[] args) {

		List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 12, 9);
//
		Predicate<Integer> predicate = number -> number % 2 == 0 && number % 3 == 0;
		numbers.stream().filter(predicate).forEach(System.out::println);

		Function<Integer, Boolean> isDivisibleBy2and3 = x -> x % 2 == 0 && x % 3 == 0;

		for (int num : numbers) {
			if (isDivisibleBy2and3.apply(num)) {
				System.out.println(num + " is Divisible by both 2 and 3");
			}
		}
	}

}
