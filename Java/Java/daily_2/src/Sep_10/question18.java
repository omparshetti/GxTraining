
// 18.	Given an unsorted array of integers, find the smallest missing positive integer
//		Input: [3, 4, -1, 1]

package Sep_10;

import java.util.Arrays;

public class question18 {

	public static void main(String[] args) {

		int[] array = { 3, 4, -1, 1 };

		Arrays.sort(array);

		System.out.println("Smallest Positive Integer in the array : " + array[0]);

	}

}
