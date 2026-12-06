package com.endava.dec8;

import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Stream;

public class AdditionUsingJava8 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
	
	
		Optional<Integer> numberOne = Optional.ofNullable(sc.nextInt());
		Optional<Integer> numberTwo = Optional.empty();
		Optional<Integer> numberThree = Optional.ofNullable(sc.nextInt());
		
		int addition = numberOne.orElse(100) + numberTwo.orElse(100)  + numberThree.orElse(100);
		
		System.out.println(addition);
	}

}
