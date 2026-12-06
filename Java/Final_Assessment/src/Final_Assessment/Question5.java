
//	Write a Java program that demonstrates exception handling. The program should:
//	Take two integer inputs.
//	Perform division of the two numbers.
//	Catch and handle ArithmeticException if the user attempts to divide by zero, displaying a user-friendly message.


package Final_Assessment;

import java.util.Scanner;

public class Question5 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		// Taking two integer inputs.
		System.out.print("Enter first Number : ");
		int firstNumber = sc.nextInt();
		
		System.out.print("Enter Second Number : ");
		int secondNumber = sc.nextInt();
		
		//demonstrating exception handling
		try {
			int division = firstNumber/secondNumber;
			System.out.println("Division of Two Numbers : " + division);
			
		} 
		//handling ArithmeticException if the user attempts to divide by zero
		catch (ArithmeticException e) {
			
			//displaying a user-friendly message
			System.out.println("Number Cannot be divided by Zero!");
		}
	}

}
