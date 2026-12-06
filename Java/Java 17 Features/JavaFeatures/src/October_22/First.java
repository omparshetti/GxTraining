package October_22;

interface Colour {
	default void display() {
		System.out.println("Displaying colour");
	}
}

interface Shape {
	default void display() {
		System.out.println("Displaying shape");
	}
}

public class First implements Colour, Shape{

	public static void main(String[] args) {
		First first = new First();
		first.display();

	}

	@Override
	public void display() {
		// TODO Auto-generated method stub
		Colour.super.display();
		Shape.super.display();
	}

}
