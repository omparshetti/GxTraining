
// 3.	Write a Java program that demonstrates encapsulation

// create a class called person that uses encapsulation. The class should have private attributes for the name, age and address. Provide public getter and setter methods to access and modify these attributes. Additionally, include a method to display the person's information. 

package Sep_11;

public class question3 {
	
	public static void main(String[] args) {
		
		Person person = new Person();
		person.setName("Om");
		person.setAge(21);
		person.setAddress("Solapur");
		
		person.display();
	}

}
