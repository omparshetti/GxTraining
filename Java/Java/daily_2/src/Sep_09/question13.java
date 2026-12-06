
// 13.	Write a program that prompts the user to enter a number until they enter a number greater than 10 using a do-while loop

package Sep_09;

import java.util.*;

public class question13 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number : ");
		int input = sc.nextInt();
		
		do {
			System.out.println("Enter number Again : ");
			input=sc.nextInt();
		}while(input<10) ;
		
		System.out.println("Exited from loop");
	}
}
