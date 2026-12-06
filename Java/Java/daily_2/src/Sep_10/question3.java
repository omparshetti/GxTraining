
// 3.	Write a Java method to count the number of vowels and consonants in a string “Assignment”

package Sep_10;

public class question3 {

	public static void main(String[] args) {
		
		String asgn = "Assignment";
		int vowels=0;
		int consonants =0;
		
		for(int i=0; i<asgn.length(); i++) {
			if((asgn.charAt(i)=='a') || (asgn.charAt(i)=='A') ||
			   (asgn.charAt(i)=='e') || (asgn.charAt(i)=='E') ||
			   (asgn.charAt(i)=='i') || (asgn.charAt(i)=='I') || 
			   (asgn.charAt(i)=='o') || (asgn.charAt(i)=='O') ||
			   (asgn.charAt(i)=='u') || (asgn.charAt(i)=='U')  ) 
			{
				vowels++;
			}
			else {
				consonants++;
			}
		}
		
		System.out.println("Letter \"Assignment\" has " + vowels + " vowels and " + consonants +" consonants");

	}

   
}
