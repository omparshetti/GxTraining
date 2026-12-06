
// 4.	Write a Java method that checks if a given string is a valid Java identifier

package Sep_09;
import java.util.*;

public class question4 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int num[] = {0,1,2,3,4,5,6,7,8,9};
//		System.out.println("number : " + number);
		System.out.println("Enter the identifier : ");
		String ident = sc.nextLine();
		
		
//		for (int i =0 ; i<ident.length();i++) {
			char firstLetter = ident.charAt(0);
//			System.out.println(firstLetter);
			
//			for(int j=0; j<num.length;j++) {
//				System.out.println(num[j]);
//				System.out.println(firstLetter);
//			System.out.println(firstLetter.isNumber);
			
			if( (firstLetter == ('_'))|| (firstLetter == '$' )){
				System.out.println("Not an Identifier");
			} 
			else if(Character.isDigit(firstLetter)) {
				System.out.println("Not an Identifier");
			}
//			else {
//				
//				for (int i=0;i<ident.length();i++) {
//					
//				
//					if(firstLetter == num[i]) {
//						System.out.println("Not a Identifier");
//						
//						
//					}
//					else {
//					
//					}
//				
//				
//			}}
			
			
//		}
			
//			Character.isJavaIdentifierPart(firstLetter[i])
			
//		}
	}

}
