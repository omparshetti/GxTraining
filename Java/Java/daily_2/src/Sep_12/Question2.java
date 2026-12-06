package Sep_12;


interface Shape {
	void area();
}

class Circle implements Shape {
	
	public int r=5;

	@Override
	public void area() {
		System.out.println("Area of circle" + r*r*3.14);
		
	}
	
}

class Rectangle implements Shape {

	@Override
	public void area() {
		System.out.println("Area of Rectangle");
	}
	
}

public class Question2 {
	
	public static void main(String[] args) {
		Shape cir = new Circle();
		cir.area();
		Shape rec = new Rectangle();
		rec.area();

	}

}
