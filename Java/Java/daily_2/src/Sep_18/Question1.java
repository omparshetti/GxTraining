
// 1.	Write a Java program to demonstrate exception handling by dividing two numbers 
//		and handling ArithmeticException (divide by zero)

package Sep_18;

import java.util.Scanner;

public class Question1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		try {
			int c = a/b;
			System.out.println(c);
		} catch(ArithmeticException e) {
			System.out.println("Number Cannot be dividedby zero");
		}
		
		sc.close();
	}

}
