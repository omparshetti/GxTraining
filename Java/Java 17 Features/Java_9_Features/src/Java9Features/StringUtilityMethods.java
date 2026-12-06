package Java9Features;

import java.util.stream.Collector;
import java.util.stream.Collectors;

public class StringUtilityMethods {

	public static void main(String[] args) {
		
		String str = " ";
		System.out.println(str.isBlank()); // checks the string is blank i.e white space of not, if it is null then we get error
		
		String str2 = "om\nom\nom";
		System.out.println(str2.lines().count()); // count number of lines
		
		String str3 = "om".repeat(5);
		System.out.println(str3); // number to times it prints

		String str4 = "  o m  ";
		System.out.println(str4.strip()); // remove all spaces
		System.out.println(str4.stripTrailing()); //remove front 
	
	}

}