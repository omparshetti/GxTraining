
//  14.	Write a Java program to find the intersection of two arrays
//		String[] s1 = {"JAVA", "SQL", "CPP", "DB2", "XML", "DB2"};
//		String[] s2 = {"CPP", "DB2", "XML", "CSHARP", "PYTHON", "DB2"};


package Sep_10;

import java.util.Arrays;

public class question14 {

	public static void main(String[] args) {
		
		String[] s1 = {"JAVA", "SQL", "CPP", "DB2", "XML", "DB2"};
		String[] s2 = {"CPP", "DB2", "XML", "CSHARP", "PYTHON", "DB2"};
		
		String[] intersection = {""};
		
		for(int i=0; i<s1.length; i++) {
			for(int j=0; j<s2.length; j++) {
				if(s1[i]==s2[j]) {
					System.out.println(i);
					System.out.println(intersection.length);
					System.out.println(j);
					System.out.println(s1[i]);
					intersection[j] = s1[i];
				}
			}
		}
		System.out.println(intersection.length);
//		for(int i=0; i<intersection.length; i++) {
//			System.out.println(Arrays.toString(intersection[i]));
//		}
//	}
	}}


