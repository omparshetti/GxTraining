package Nov_6_2;

//ExampleClass.java
public class ExampleClass {

private String message;

// Public constructor
public ExampleClass() {
   this.message = "Default message";
}

// Constructor with one parameter
public ExampleClass(String message) {
   this.message = message;
}

public void printMessage(String message) {
   System.out.println("Message: " + message);
}

public void greetUser(String name) {
   System.out.println("Hello, " + name + "!");
}

private void privateMethod() {
   System.out.println("Private method invoked!");
}

public String getMessage() {
   return message;
}
}
