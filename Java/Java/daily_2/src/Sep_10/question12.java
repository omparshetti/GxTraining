
// 12.	Write a Java program to convert Array into String and String into Array

package Sep_10;

import java.util.Arrays;

public class question12 {

	public static void main(String[] args) {
		
		int[] array = { 1, 4, 26, 11, 30, 20, 88, 11, 50, 69 };
		
		// arrays to String
		 System.out.println("Array Converted to String : \n"+ Arrays.toString(array));
		 
		 // String to Character array
		 
		 String string = "This is a String which is going to convert into array";
		 
		 char[] cArray = string.toCharArray();
		 
		 System.out.println("\nString Converted to Charater Array : ");
		 for(char c : cArray) {
			 System.out.print(c);
		 }
			
	}

}
