
//	Write a Java program that demonstrates the use of interfaces. Create an interface Animal with a method sound().
//	Create two classes, Dog and Cat, that implement the Animal interface.
//	Each class should provide its own implementation of the sound() method.

package Final_Assessment;

// Creating an interface Animal with a method sound()
interface Animal{
	abstract void sound();
}

// creating class Dog and implementing the Animal interface
class Dog implements Animal{

	@Override
	public void sound() {
		
		System.out.println("Dog Barks");
	}
	
}

//creating class cat and implementing the Animal interface
class Cat implements Animal{

	@Override
	public void sound() {
		
		System.out.println("Cat Mewos");
	}
	
}


// main class
public class Question4 {

	public static void main(String[] args) {

		// creating object of dog and the calling the method sound()
		Animal dog = new Dog();
		dog.sound();
		
		// creating object of cat and the calling the method sound()
		Animal cat = new Cat();
		cat.sound();

	}

}
