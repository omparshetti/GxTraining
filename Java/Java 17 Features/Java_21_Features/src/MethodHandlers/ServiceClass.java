package MethodHandlers;

public class ServiceClass {

	public static String callStaticMethod(String name) {
		return "Calling Static Method in Service Class" + name;

	}

	private void invokeInstanceMethod() {
		System.out.println("Calling Instance Method in Service Class");
	}

	public static int sum(int... numbers) {
		int sum = 0;
		for (int num : numbers) {
			sum += num;
		}
		return sum;
	}

	public static int multiply(int a, int b) {
		return a * b;
	}

	public static boolean isEmpty(String input) {
		return input == null || input.isEmpty();
	}

}
