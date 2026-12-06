
// 10.	Write a program that prints the first 10 numbers of the Fibonacci sequence using a for loop.

package Sep_09; 

public class question10 {

	public static void main(String[] args) {
		
		int a = 0;
		int b = 1;
		int c;
		System.out.print(a+" "+b);
		for (int i=0; i<8; i++) {
			c=a+b;
			System.out.print(" "+c);
			a=b;
			b=c;
			
		}

	}

}
