
// 15.	Write a Java program to reverse an array without using an additional array

package Sep_10;

public class question15 {

	public static void main(String[] args) {

		int[] array = { 1, 4, 26, 11, 30, 20, 88, 11, 50, 69 };

		for (int i = 0, j = array.length - 1; i < array.length && j >= i; i++, j--) {

			int temp;
			temp = array[i];
			array[i] = array[j];
			array[j] = temp;

		}

		System.out.println("Reverse of the array : ");
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}

	}

}
