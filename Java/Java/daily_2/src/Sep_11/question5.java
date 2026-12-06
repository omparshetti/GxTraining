
// 5.	Write a Java program that demonstrates the concepts of 
//		inheritance, method overriding, and polymorphism. 
//		In the program, create a base class Galaxe 
//		with a method getEmployee(), and two derived classes Aviator and Voyager 
//		that override the getEmployee() method. 
//		Create a main method to show how polymorphism allows you to call the 
//		overridden methods using a reference of the base class.

package Sep_11;

public class question5 {

	public static void main(String[] args) {

		Q5_GalaxE employee = new Q5_GalaxE();
		System.out.println(employee.GetEmployee());
		
		
		// here the polymorphism allows us to call the overridden methods using a reference of the base class
		Q5_GalaxE a = new Avaitor();
		System.out.println(a.GetEmployee());
		
		Q5_GalaxE v = new Voyager();
		System.out.println(v.GetEmployee());
	}
//	system.out.println(employee.GetEmployee());
}
