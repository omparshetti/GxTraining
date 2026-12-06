
// 8.	Write a Java program to declare and use instance, local, and static variables

package Sep_09;

public class question8 {

	static int a = 100; // Static Variable a

	void number() {

		int b = 200; // Local Variable b
	}

	public static void main(String[] args) {

		System.out.println(a);

		for (int b = 0; b < 5; b++) { // Instance Variable b
			System.out.println(b);
		}

	}
}
