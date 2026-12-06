package Nov_6_2;

import java.lang.reflect.Method;
import java.lang.reflect.Constructor;

public class ReflectionUtils {

// Count the number of methods in a given class
public static int countMethods(Class<?> clazz) {
	Method[] methods = clazz.getDeclaredMethods();
	return methods.length;
}

// Print the method names of a given class
public static void printMethodNames(Class<?> clazz) {
   Method[] methods = clazz.getDeclaredMethods();
   System.out.println("Methods in " + clazz.getSimpleName() + ":");
   for (Method method : methods) {
       System.out.println("- " + method.getName());
   }
}

// Invoke a method by name and parameter using reflection
public static void invokeMethod(Object obj, String methodName, Object... params) throws Exception {
   Class<?> clazz = obj.getClass();
   Class<?>[] paramTypes = new Class[params.length];
   for (int i = 0; i < params.length; i++) {
       paramTypes[i] = params[i].getClass();
   }
   
   Method method = clazz.getMethod(methodName, paramTypes);
   method.invoke(obj, params);
}

// Count the number of constructors in a given class
public static int countConstructors(Class<?> clazz) {
   Constructor<?>[] constructors = clazz.getDeclaredConstructors();
   return constructors.length;
}

// Print the constructors of a given class
public static void printConstructorDetails(Class<?> clazz) {
   Constructor<?>[] constructors = clazz.getDeclaredConstructors();
   System.out.println("Constructors in " + clazz.getSimpleName() + ":");
   for (Constructor<?> constructor : constructors) {
       System.out.println("- " + constructor.getName());
   }
}
}

