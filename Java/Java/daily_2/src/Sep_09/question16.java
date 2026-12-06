
// 16.	Write a program that prints numbers from 1 to 50 but stops if a number is a multiple of 7 and skips printing numbers that are even. Use both continue and break statements

package Sep_09;

public class question16 {

	public static void main(String[] args) {

		for (int i = 1; i <= 50; i++) {
			if (i % 2 == 0) {
				continue;

			} else {
				System.out.println(i);
				if (i % 7 == 0) {

					break;
				}

			}

		}

	}
}
