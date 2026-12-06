package Sep_20;
//Java Program Demonstrating Working of matches() Method

//Pattern class

//Importing Pattern class from java.util.regex package
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.io.*;
import java.util.regex.*;

//Main class
class Main {

	// Main driver method
	public static void main(String args[])
	{
		//----------> Pattern -----------
		
		// Following line prints "true" because the whole
		// text "geeksforgeeks" matches pattern
		// "geeksforge*ks"
//		System.out.println(Pattern.matches(
//			"geeksforge*ks", "geeksforgeeks"));
//
//		// Following line prints "false" because the whole
//		// text "geeksfor" doesn't match pattern "g*geeks*"
//		System.out.println(
//			Pattern.matches("ge*ksfor", "geeksfor"));
		
		//--------------> Matcher Class -------------------
		// Java program to demonstrate working of
		// String matching in Java

		// Importing Matcher and Pattern class

				// Create a pattern to be searched
				// Custom pattern
//				Pattern pattern = Pattern.compile("geeks");
//
//				// Search above pattern in "geeksforgeeks.org"
//				Matcher m = pattern.matcher("geeksforgeeks.org");
//
//				// Finding string using find() method
//				while (m.find())
//
//					// Print starting and ending indexes
//					// of the pattern in the text
//					// using this functionality of this class
//					System.out.println("Pattern found from " + m.start() + " to " + (m.end() - 1));
		
		
		// -------------> Regular Expression ---------------
		
		// Java Program to implement regex



				// Check if all elements are numbers
				System.out.println(Pattern.matches("\\d+", "1234"));

				// Check if all elements are non-numbers
				System.out.println(Pattern.matches("\\D+", "1234"));

				// Check if all the elements are non-numbers
				System.out.println(Pattern.matches("\\D+", "Gfg"));

				// Check if all the elements are non-spaces
				System.out.println(Pattern.matches("[a-zA-z]\\s+[a-zA-z]", ""));

	}
}
