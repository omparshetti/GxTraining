
// 6.	Write a Java program to demonstrate the use of arithmetic, relational, and logical operators.

package Sep_09;

public class question6 {

	public static void main(String[] args) {
		int a = 5;
		int b = 10;
		int c = 2;
		
		// Arithmetic Operators
		System.out.println("\nArithmetic Operators - ");
		System.out.println(a+b);
		System.out.println(b-c);
		System.out.println(a*c);
		System.out.println(b/c);
		System.out.println(a%c);
		
		// Relational Operators
		int d = 10;
		System.out.println("\nRelational Operators - ");
		System.out.println(b==d);
		System.out.println(b!=d);
		System.out.println(c<d);
		System.out.println(a>b);
		
		// Logical Operators
		System.out.println("\nLogical Operators - ");
		System.out.println((b == 10) && (d == 10));
		System.out.println((b == 10) || (d == 0));
		System.out.println(!(a>c));
		
	}

}
