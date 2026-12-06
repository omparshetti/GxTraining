package Nov_6_2;


import java.util.Scanner;

public class ReflectionExample {

public static void main(String[] args) {
   // Scanner to interact with the user
   Scanner scanner = new Scanner(System.in);
   
   // Get some input from the user
   System.out.println("Enter your name: ");
   String name = scanner.nextLine();
   
   System.out.printf("Enter a message %s: ".formatted(name));
   String message = scanner.nextLine();
   
   // Create an instance of ExampleClass
   ExampleClass example = new ExampleClass();
   
   // Use ReflectionUtils to count methods and constructors, and print details
   try {
       Class<?> clazz = example.getClass();
       
       // Count and print methods
       System.out.println("Methods in " + clazz.getSimpleName() + ":");
       int methodCount = ReflectionUtils.countMethods(clazz);
       System.out.println("Number of methods: " + methodCount);
       ReflectionUtils.printMethodNames(clazz);
       
       // Print the number of constructors
       int constructorCount = ReflectionUtils.countConstructors(clazz);
       System.out.println("\nNumber of constructors in " + clazz.getSimpleName() + ": " + constructorCount);
       ReflectionUtils.printConstructorDetails(clazz);

       // Invoke methods using ReflectionUtils
       System.out.println("\nUsing Reflection to invoke methods:");
       ReflectionUtils.invokeMethod(example, "printMessage", message);
       ReflectionUtils.invokeMethod(example, "greetUser", name);

   } catch (Exception e) {
       e.printStackTrace();
   } finally {
       scanner.close();
   }
}
}

