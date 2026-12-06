
// 2.	Write a Java program that demonstrates the difference between implicit and explicit type casting

package Sep_09;

public class question2 {

	public static void main(String[] args) {
		// Implicit Type casting
		
		char a = 'A';
		int A = a;
		System.out.println(A);
		
		int b = 26;
		float B = b;
		System.out.println(B);
		
		float c = 11.10f;
		double C = c;
		System.out.println(C);
		
		
		// Explicit TypeConversion
		
		int d = 68;
		String D = Integer.toString(d);
		System.out.println(D);
		
		int e = 69;
		char E = (char)e;
		System.out.println(E);
		
		float f = 99.99f;
		int F = (int)f;
		System.out.println(F);
	    
	}

}
