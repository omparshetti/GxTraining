package Sep_12;


abstract class ShapeQ6{
	abstract void draw();
}

class CircleQ6 extends ShapeQ6{

	@Override
	void draw() {
		System.out.println("Circle is Drawing");
	}
	
}

class RectangleQ6 extends ShapeQ6{

	@Override
	void draw() {
		System.out.println("Rectangle is Drawing");	
	}
	
}

public class Question6 {

	public static void main(String[] args) {
		ShapeQ6 circle = new CircleQ6();
		ShapeQ6 rectangle = new RectangleQ6();
		
		circle.draw();
		rectangle.draw();
	}
}
