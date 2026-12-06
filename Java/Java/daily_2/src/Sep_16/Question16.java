
// 16.	Write a Java program rotate the elements of an ArrayList by a given number of positions

package Sep_16;

import java.util.ArrayList;
import java.util.Scanner;

public class Question16 {

	public static void main(String[] args) {

		ArrayList<Integer> numbers = new ArrayList<Integer>();
		numbers.add(5);
		numbers.add(9);
		numbers.add(2);
		numbers.add(26);
		numbers.add(11);
		numbers.add(80);
		numbers.add(13);
		numbers.add(24);
		numbers.add(48);
		numbers.add(-10);

		ArrayList<Integer> newList = new ArrayList<Integer>();

		Scanner sc = new Scanner(System.in);

		System.out.println(numbers);
		System.out.print("Enter no. of Rotations : ");
		int rotate = sc.nextInt();

//		int rotate = 2;

		for (int i = rotate; i > 0; i--) {
			numbers.addFirst(numbers.removeLast());
		}

		numbers.addAll(newList);
		System.out.println(numbers);

	}

}
