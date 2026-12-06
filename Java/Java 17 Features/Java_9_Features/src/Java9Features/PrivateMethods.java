package Java9Features;

//Private methods cannot be abstract.
//They can only be used within the interface.
//Private static methods can be used inside both static and non-static methods.
//Private non-static methods cannot be used inside private static methods

interface DemoPrivate{
	
	// abstract method
	public abstract void abstractMethod();
	
	// default method
	default void defaultMethod() {
		System.out.println("Default Method");
		privateMethod(); // calling private method
	}
	
	// static method
	public static void staticMethod() {
		System.out.println("Static Method");
		privateStaticMethod(); // calling private static method
	}
	
	// private method // we can use private methods inside the interface only
	private void privateMethod() {
		System.out.println("Private Method");
	}
	
	// private static method
	private static void privateStaticMethod() {
		System.out.println("Private Static Method");
	}
	

}

public class PrivateMethods implements DemoPrivate{

	public static void main(String[] args) {
		
		PrivateMethods demo = new PrivateMethods();
		
		demo.abstractMethod();
		demo.defaultMethod();
		DemoPrivate.staticMethod();
		
	}

	@Override
	public void abstractMethod() {
		System.out.println("Abstract Method");
	}

}
