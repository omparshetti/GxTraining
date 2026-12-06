
// question5

package Sep_09;

import java.util.*;

public class question5 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your Keyword : ");
		
		String inputKey = sc.nextLine();
		
		String[] keywords = {
	            "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class", "const", "continue", 
	            "default", "do", "double", "else", "enum", "extends", "final", "finally", "float", "for", "goto", "if", 
	            "implements", "import", "instanceof", "int", "interface", "long", "native", "new", "null", "package", 
	            "private", "protected", "public", "return", "short", "static", "strictfp", "super", "switch", "synchronized", 
	            "this", "throw", "throws", "transient", "try", "void", "volatile", "while"
	        };
		
			int i=0; 
			do {
			
//			if(inputKey == keywords[i]) {
//				System.out.println("This is a Java Reserved Keyword");
//			}
			if(inputKey == keywords[i]) {
				System.out.println(keywords[i]);
				System.out.println("This is a Java Reserved Keyword");
				
			}
			else {
				System.out.println("This is not a Java Reserved Keyword");
				
			}
			i++;
			}while(i<keywords.length);
		}

	}


