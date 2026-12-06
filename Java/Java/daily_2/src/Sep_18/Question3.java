
// 3.	Write a Java program that uses a custom exception to check if a person is eligible to vote (must be 18 years or older)

package Sep_18;

import java.util.Scanner;

class AgeException extends Exception {
	
	AgeException(String errorMessage) {
		super(errorMessage);
	}
}

public class Question3 {

	static void ageValidate(int age) throws AgeException{
		
		if(age<18) {
			throw new AgeException("Age is not Valid");
		}
		else {
			System.out.println("Valid Age");
		}
	}
	
	public static void main(String[] args) throws AgeException {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Your Age : ");
		try {
		int age = sc.nextInt();
		ageValidate(age);
		} catch(AgeException e) {
			System.out.println("Invalid Age for Voting");
		}
	}
}
