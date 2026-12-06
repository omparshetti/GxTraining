
//  1.	Write a Java class Galaxe with attributes employee, age, and designation.
//		Create a constructor and a method to display the details of a galaxe

package Sep_11;

public class question1 {

	public static void main(String[] args) {
		
		Galaxe employee = new Galaxe(4596,21,"Associate Developer");
		employee.displayinfo();
		
		// by using static
//		Galaxe.displayinfo(4596,21,"Associate Developer");
		
		//by using copy constructor
//		Galaxe employee = new Galaxe(4596,21,"Associate Developer");
//		employee.displayinfo();
		
		
		
		
	}

}
