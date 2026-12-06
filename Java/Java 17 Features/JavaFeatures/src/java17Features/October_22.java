package java17Features;

interface Colour {
	void paint();

	default void mixColors() {
		System.out.println("Mixing red and blue to create purple.");
	}

	static void cleanBrushes() {
		System.out.println("Cleaning all paint brushes.");
	}
}

interface Shape {
	void drawShape();

	default void measureCanvas() {
		System.out.println("Measuring the canvas.");
	}

	static void prepareCanvas() {
		System.out.println("Preparing the canvas for painting.");
	}
}

public class October_22 implements Colour, Shape {

	private String drawing;
	
	October_22 omp = new October_22(drawing);

	October_22(String drawing) {
		this.drawing = drawing;
	}
	
//	@Override
//	static void cleanBrushes() {
//		System.out.println("Cleaning all paint brushes.");
//	}
//	
//	@Override
//	default void measureCanvas() {
//		System.out.println("Measuring the canvas.");
//	}
	
	@Override
	public void drawShape() {
		measureCanvas();
		System.out.println(drawing + " is being shaped.");
	}

	@Override
	public void paint() {
		mixColors();
		System.out.println(drawing + " is being painted.");
	}

	public static void main(String[] args) {
		
		Colour.cleanBrushes();
		Shape.prepareCanvas();

		October_22 masterpiece = new October_22("Masterpiece");
		masterpiece.paint();
		masterpiece.drawShape();
	}

}
