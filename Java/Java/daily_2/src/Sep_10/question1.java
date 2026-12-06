
//  1.	Write a Java method that checks if a given string is a valid Java identifier //
//		myVariable
//		1invalid
//		$validIdentifier
//		_valid
//		my-variable
//		int
//		myVariable2


package Sep_10;

import java.util.*;

public class question1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Identifier : ");
		
		String ident = sc.nextLine();
		
		for(int i=0; i<ident.length(); i++) {
			if((ident.charAt(i)=='$') || (ident.charAt(i)=='_')) {
				System.out.println("Invalid Identifier");
			}
			else if(Character.isDigit(ident.charAt(i))) {
				System.out.println("Invalid Identifier");
			}
			else {
				System.out.println("Valid Identifier");
			}
		}

	}

}
