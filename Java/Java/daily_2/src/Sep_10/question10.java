
// 10.	Write a Java method to count the number of tokens in a string "Java CPP SQL CSHARP"  using StringTokenizer 

package Sep_10;

import java.util.StringTokenizer;

public class question10 {

	public static void main(String[] args) {
		String lang = "Java CPP SQL CSHARP";
		
		StringTokenizer st = new StringTokenizer(lang,",");
		
		System.out.println(st.countTokens()); // counts tokens in array
		
		// for printing the tokens in the string 
//		while(st.hasMoreTokens()) {
//			System.out.println(st.nextToken());
//		}
				
				
				
				
				
				
				
				
				

	}

}
