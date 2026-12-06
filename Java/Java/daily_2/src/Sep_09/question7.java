
// 7.	Write a Java program that shows the use of bit wise operators

package Sep_09;

public class question7 {

	public static void main(String[] args) {
		int a = 3;
		int b = 9;
		
		// bitwise and
		System.out.println("a & b : "+ (a & b));
		
		// bitwise or
		System.out.println("a | b : "+ (a | b));
		
		// bitwise xor
		System.out.println("a ^ b : "+ (a ^ b));
		
		// bitwise not
		System.out.println("~b : "+ (~b));
	}

}
