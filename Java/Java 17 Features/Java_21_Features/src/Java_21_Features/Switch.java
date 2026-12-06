package Java_21_Features;

import java.util.Scanner;

public class Switch {
	public static void main(String[] args) {
	
//		Scanner sc = new Scanner(System.in);
//		int day = sc.nextInt();
//		
//		int result = switch(day) {
//		case 1 -> 1;
//		default -> throw new IllegalArgumentException("Unexpected value: " + day);
//		};
//		
//		System.out.println(result);
		
		Object obj = 21;
//		Object obj = "Java 21";
		String result = switch (obj) {
			case Integer i -> "Integer: " + i;
		    case String s -> "String: " + s;
		    default -> "Unknown type";
		};
	    System.out.println(result);
		
		
//	    Object object = "This is Om";
//	    int a = 27;
//	    String str = switch (a) {
////	    case 3 -> syso;
////	    case String j -> "String: " + j;
//	    cas -> "Done"; 
//	    default -> "Unknown Type";
//	    };
//	    
//	    System.out.println(str);
	    
	}
}
