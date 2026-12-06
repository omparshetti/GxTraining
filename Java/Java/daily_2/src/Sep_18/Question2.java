
// 2.	Write a Java program to demonstrate exception handling using multiple catch blocks,
//		handling both ArrayIndexOutOfBoundsException and ArithmeticException

package Sep_18;

public class Question2 {

	public static void main(String[] args) {

		int a = 4;
		int b = 0;

		try {
			
			// ArithmeticException
			int c = a/b;
			System.out.println(c);
			
			//ArrayIndexOutOfBoundsException
			int[] array = { 1, 2, 3, 4, 5 };
			array[8] = 8;
			
		} catch (ArithmeticException e) {
			System.out.println("Number Cannot be dividedby zero");
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(("Array Index Out of Bounce Exception"));
		}
	}
}
