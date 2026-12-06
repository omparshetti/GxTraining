
//	Write a Java program that demonstrates the use of the Lambda Expression in Java 
//	by implementing a simple functional interface Calculator with an abstract method calculate(int a, int b).
//	Use the lambda expression to perform addition and multiplication operations.

package Final_Assessment;

import java.util.Scanner;

// implementing a simple functional interface Calculator with an abstract method calculate(int a, int b).
interface Calculator {
	abstract void calculate(double a, double b);
}

// main class
public class Question6 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// taking two inputs
		System.out.print("Enter a : ");
		double a = sc.nextDouble();

		System.out.print("Enter b : ");
		double b = sc.nextDouble();

		// addition of that two numbers using lambda function
		Calculator add = (double c, double d) -> {
			System.out.println("Multiplication of Two Numbers : " + (c + d));
		};

		// multiplication of that two numbers using lambda function
		Calculator multiply = (double c, double d) -> {
			System.out.println("Multiplication of Two Numbers : " + c * d);
		};

		// calling that methods
		add.calculate(a, b);
		multiply.calculate(a, b);

	}

}
