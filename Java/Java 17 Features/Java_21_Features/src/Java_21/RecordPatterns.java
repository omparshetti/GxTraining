package Java_21;


public class RecordPatterns {
	
	public sealed interface Shape permits Circle, Rectangle { }

	public record Circle(Point center, int radius) implements Shape { }
	public record Rectangle(Point topLeft, Point bottomRight) implements Shape { }
	public record Point(int x, int y) { }

	// Calculate area based on the shape type
	public static double calculateArea(Shape shape) {
	    return switch (shape) {
	        case Rectangle(var topLeft, var bottomRight) ->
	            (bottomRight.x() - topLeft.x()) * (bottomRight.y() - topLeft.y());
	        case Circle(_, var radius) ->
	            Math.PI * radius * radius;
	        default ->
	            throw new IllegalStateException("Unknown shape: " + shape);
	    };
	}

	public static void main(String[] args) {
	    Shape shape = new Rectangle(new Point(0, 0), new Point(10, 5));
	    double area = calculateArea(shape);
	    System.out.println("Area: " + area);
	}

}
