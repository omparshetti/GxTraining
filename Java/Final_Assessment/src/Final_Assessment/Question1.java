
// Write a Java program that calculates the factorial of a number using a for loop. Your program should prompt the user for input.

package Final_Assessment;

import java.util.Scanner;

public class Question1 {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the Number : ");
		int n = sc.nextInt();
		
		int fact = 1;
		
		for(int i=1; i<=n; i++) {
			fact = fact * i;
		}
		
		System.out.println("factorial of the number : "+fact);

	}

}
