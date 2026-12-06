
// 11.	Write a Java program to find duplicate elements in an array

package Sep_10;

public class question11 {

	public static void main(String[] args) {

		int[] arr = { 1, 4, 26, 11, 30, 20, 88, 11, 50, 69 };

		int count = 0;

		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					System.out.println("Duplicate element in the array is : " + arr[i]);
				}
			}
		}
	}
}
