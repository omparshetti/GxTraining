package Java_21_Features;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Scanner;

// creating the person class
class Person {

	// creating fields
	private String name;
	private int age;

	// creating constructor
	public Person() {
	};

	Person(String name, int age) {
		this.name = name;
		this.age = age;
	}

	// getters and setters
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	// private method
	private void privateMethod() {
		System.out.println("Private Method");
	}

}

public class ReflectionApi {
	public static void main(String[] args) {

		try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("1.Class Name");
			System.out.println("2.Get Modifiers");
			System.out.println("3.Get Interfaces");
			System.out.println("4.Get Fields");
			System.out.println("5.Get Methods");
			System.out.println("6.Get Constructors");

			int choice = scanner.nextInt();

			// creating class object
			Class<?> person = Person.class;

			switch (choice) {
			case 1 -> {
				// calling the class name
				System.out.println("Class Name : " + person.getName());
			}

			case 2 -> {
				// get modifiers
				int modifiers = person.getModifiers();
				System.out.println("Class Modyfiers : " + Modifier.toString(modifiers));
			}

			case 3 -> {
				// get identifiers
				Class<?>[] interfaces = person.getInterfaces();
				for (Class<?> ifaces : interfaces) {
					System.out.println("Interfaces : " + ifaces.getName());
				}
			}

			case 4 -> {
				// get fields
				Field[] fields = person.getClass().getDeclaredFields();
				System.out.println("Fields - ");
				for (Field field : fields) {
					System.out.println(" - " + field.getName() + ", Type : " + field.getType().getName());
				}
			}

			case 5 -> {
				// get methods
				Method[] methods = person.getClass().getMethods();
				System.out.println("Methods - ");
				for (Method method : methods) {
					System.out.println(" - " + method.getName() + ", Return Type : " + method.getReturnType());

					Class<?>[] paramaterTypes = method.getParameterTypes();
					System.out.println(" Parameters - ");
					for (Class<?> paraTypes : paramaterTypes) {
						System.out.println(" - " + paraTypes.getName() + " ");
					}
					System.out.println();
				}
			}

			case 6 -> {
				// get Constructors
				Constructor<?>[] constructors = person.getClass().getDeclaredConstructors();
				System.out.println("Constructors : ");
				for (Constructor<?> constructor : constructors) {
					System.out.println(" - " + constructor.getName());

					Class<?>[] parameterTypes = constructor.getParameterTypes();
					System.out.println("Constructors - ");
					for (Class<?> paraTypes : parameterTypes) {
						System.out.println(" " + paraTypes.getName() + " ");
					}
				}
			}

			default -> System.out.println();
			}
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		;
	}

}

//Object person = new Person(null, 0);
//
//// getting details of the fields
//Field[] fields = person.getClass().getDeclaredFields();
//for (Field field : fields) {
//	System.out.println(field.getName());
//}
//
//System.out.println("____________________________________");
//
//// details of the constructor
//Constructor<?>[] constructors = person.getClass().getDeclaredConstructors();
//for (Constructor<?> constructor : constructors) {
//	System.out.println(constructor.getName());
//}
//
//System.out.println("____________________________________");
//
//// details of the methods
//Method[] methods = person.getClass().getDeclaredMethods();
//for (Method method : methods) {
//	System.out.println(method.getName());
//	System.out.println(method.getParameterTypes());
//	System.out.println(method.getReturnType());
//}
//
//System.out.println("____________________________________");
//
//// not printing -
//Method methodOne = person.getClass().getDeclaredMethod("MethodOne");
//
//
//Class<?>[] parameters = methodOne.getParameterTypes();
//for (Class<?> parameterTypes : parameters) {
//	System.out.println(parameterTypes.getName());
//}
//
////Class<?>[] parameters = methods.getParameterTypes();
////for(Class<?> parameter : parameters) {
////	System.out.println(parameter.getName());
////}
//
//System.out.println("____________________________________");
//
//// Modifying Fields -
//Field nameField = person.getClass().getDeclaredField("name");
//nameField.setAccessible(true);
//nameField.set(person, "nameFieldUpdated");
//System.out.println(nameField.get(person));
//
//// Modifying Constructor -
//
//Class<?> clazz = person.getClass();
//Method method = clazz.getDeclaredMethod("MethodOne");
//method.setAccessible(true);
//
//Person persons = new Person(null, 0);
//try {
//	method.invoke(persons, args); // invokes the method and executes the method
//} catch (IllegalAccessException | InvocationTargetException e) {
//	// TODO Auto-generated catch block
//	e.printStackTrace();
//}
