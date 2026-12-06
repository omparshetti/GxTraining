
// 13.	Write a Java program to check the equality of two arrays

package Sep_10;

import java.util.Arrays;

public class question13 {

	public static void main(String[] args) {

		int[] array1 = { 1, 4, 26, 11, 30, 20, 88, 11, 50, 69 };
		int[] array2 = { 1, 4, 26, 11, 30, 20, 88, 11, 50, 69 };
		
		// using Arrays.equals to check weather the arrays are equal or not, it can check exact index too 
		System.out.println(Arrays.equals(array1, array2));

	}

}
