
// 14.	Write a program that prints the names of all students in an array using a for-each loop.

package Sep_09;

public class question14 {

	public static void main(String[] args) {
		String[] students = {"Om","Rushikesh","Vinayak","Prathmesh","Soham","Pratik","Dramaraj","Sourabh"};
		
		for(String stud : students) {
			System.out.println(stud);
		}
	}

}
