
// 17.	Write a program that prints all the numbers from 1 to 100, but skips printing numbers that are multiples of 3 

package Sep_09;

public class question17 {

	public static void main(String[] args) {
		for (int i=1; i<=100; i++) {
			if(i%3==0) {
				continue;
			}
			System.out.println(i);
		}

	}

}
