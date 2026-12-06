
// 9.	Write a Java program that accepts a string from the user, reverses it, and checks if it is a palindrome

package Sep_09;

import java.util.*;

public class question9 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the String : ");
		String input = sc.nextLine();
		int count = 0;
		
		int i=0;
		int j=input.length()-1;
		
	
			
			while(i<input.length() && j>=i) {
				if(input.charAt(i)==input.charAt(j)) {
					count++;
				}
				else {
					break;
				}
//				System.out.println("i count : "+input.charAt(i)+"\n"+"j count : "+input.charAt(j));
				
				i++;
				j--;
			}
//			System.out.println(count);
			if((input.length()%2)==0) {
				if((count*2)==input.length()) {
					System.out.println("Given String is a Palindrome");
				}
				else {
					System.out.println("Given String is not a Palindrome");
				}
			}
			else {
				if(((count*2)-1)==input.length()) {
					System.out.println("Given String is a Palindrome");
				}
				else {
					System.out.println("Given String is not a Palindrome");
				}
			}
			
		}
		}


	


