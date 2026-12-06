package Sep_12;

import java.util.*;

abstract class ShapeQ7{
	abstract double getPerimeter();
	abstract double getArea();
}

class CircleQ7 extends ShapeQ7{
	double radius = 5;
	@Override
	double getPerimeter() {
		
		return 2*3.14*radius;
	}

	@Override
	double getArea() {
		return 3.14*radius*radius;
	}
}

class RectangleQ7 extends ShapeQ7{

	double width = 2;
	double height = 3;
	@Override
	double getPerimeter() {
		return 2*(width+height);
	}

	@Override
	double getArea() {
		return width * height;
	}
}

class SquareQ7 extends RectangleQ7{
	double side = 9;
	@Override
	double getPerimeter() {
		return side*4;
	}

	@Override
	double getArea() {
		return side*side;
	}
}
public class Question1 {
public static void main(String[] args) {
		
		ShapeQ7 circle = new CircleQ7();
		ShapeQ7 rectangle = new RectangleQ7();
		RectangleQ7 square = new SquareQ7();
		
		System.out.println("Perimeter of Circle : "+circle.getPerimeter());
		System.out.println("Area of Circle : "+circle.getArea());
		System.out.println("Perimeter of Rectangle : "+rectangle.getPerimeter());
		System.out.println("Area of Rectangle : "+rectangle.getArea());
		System.out.println("Perimeter of Square : "+square.getPerimeter());
		System.out.println("Area of Square : "+square.getArea());
		
		
//		System.out.println(circle.equals(rectangle));
		
	}
}


//interface ShapeQ7 {
////	abstract double getCircleArea(double i);
//	abstract double getArea();
//
//	abstract double getPerimeter();
//}
////
//class CircleQ7 implements ShapeQ7 {
//	
//	static Scanner sc = new Scanner(System.in);
//	public static double radius;
//	
//	public static void main(String[] args) {
//		System.out.println("Enter the Radius of Circle : ");
//		radius = sc.nextDouble();
//		
//	}
//
//	@Override
//	public double getArea() {
//		
//		// TODO Auto-generated method stub
//		return 3.14*radius;
//	}
//
//	@Override
//	public double getPerimeter() {
//		// TODO Auto-generated method stub
//		return 2*3.14*radius;
//	}
//}
////
//class RectangleQ7 implements ShapeQ7 {
//
//	static Scanner sc = new Scanner(System.in);
//	private double width;
//	private double height;
//	
//	public static void main(String[] args) {
//		System.out.println("Enter the Width of Rectangle : " + sc.nextDouble());
//		System.out.println("Enter the Height of Rectangle : " + sc.nextDouble());
//	}
//
//	@Override
//	public double getPerimeter() {
//		// TODO Auto-generated method stub
//		return width*height;
//	}
//
//	@Override
//	public double getArea() {
//		// TODO Auto-generated method stub
//		return 2*(width+height);
//	}
//}
////
//public class q1 {
//
//	public static void main(String[] args) {
//		ShapeQ7 circle = new CircleQ7();
//		ShapeQ7 rectangle = new RectangleQ7();
//		System.out.println("Perimeter of Circle : " + circle.getPerimeter());
//		System.out.println("Area of Circle : " + circle.getArea());
//		System.out.println("Perimeter of Rectangle : " +rectangle.getPerimeter());
//		System.out.println("Area of Rectangle : " +rectangle.getArea());
//
//	}
//
//}

