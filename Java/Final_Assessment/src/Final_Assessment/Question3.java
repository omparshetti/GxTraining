
//	Write a Java program to create a class Rectangle with the following:
//	Fields: length and width.
//	Methods: calculateArea() and calculatePerimeter().
//	Create objects of Rectangle and calculate the area and perimeter of different rectangles.

package Final_Assessment;

import java.util.Scanner;

// creating class rectangle
class Rectangle{
	double length;
	double width;
	
	// cunstructor
	Rectangle(double length, double width){
		this.length=length;
		this.width = width;
	}
	
	public double calculateArea(){
		return length*width;
	}
	
	public double calculatePerimeter() {
		return 2*(length + width);
	}
}

// main class
public class Question3 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the Length of Rectangle : ");
		double length = sc.nextDouble();
		
		System.out.print("Enter the Length of Rectangle : ");
		double width = sc.nextDouble();
		
		Rectangle rectangle = new Rectangle(length, width);
		
		System.out.println("\nArea of the Rectangle : " + rectangle.calculateArea());
		System.out.println("Perimeter of the Rectangle : " + rectangle.calculatePerimeter());
	
	}

}
