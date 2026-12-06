
package Sep_09;

import java.util.*;
public class question20 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int[][] students=new int[3][3] ;
		int marks;
//		int science;
//		int english;
		
		for(int i=0; i<=2; i++) {
			System.out.println("Enter the Student "+ (i+1) + " details : ");
			for(int j=0; j<=2; j++)
			
				
				students[i][j] = sc.nextInt();
				
		}
//		
//		for(int i=0; i<=2; i++) {
//			for(int j=0;j<=2;j++) {
//			System.out.print(students[i][j] + " ");
//		}
//			System.out.println();
//		}	
//		
		for(int i=0; i<=2; i++) {
			for(int j=0;j<=2;j++) {
				if(students[i][j]>90) {
					System.out.println("Student " + (i+1) + " gets 'A' Grade");
					break;
				}
				else if((students[i][0]>90) && ((students[i][1]<=80) || (students[i][2]<=80))) {
					System.out.println("Student " + (i+1) + " gets 'B' Grade");
					break;
				}
				else if((students[i][1]>90) && ((students[i][0]<=80) || (students[i][2]<=80))){
					System.out.println("Student " + (i+1) + " gets 'C' Grade");
					break;
				}
				else if(students[i][j]<70) {
					System.out.println("Student " + (i+1) + " gets 'F' Grade");
					break;
				}
				else {
					System.out.println("Student " + (i+1) + " gets 'D' Grade");
					break;
				}
		}
		
		}	
		
		
		
		
		// marks are in { Maths, Science, English }
//		int[] student1= {100,99,98};
//		int[] student2= {99,80,87};
//		int[] student3= {78,99,98};
//		int[] student4= {69,90,98};
//		int[] student5= {72,73,74};
		
		
		
	}

}
