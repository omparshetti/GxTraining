package Sep_12;

interface MathOperation {
	static void add() {
		System.out.println("This is the static add method inside the interface");
	}
}

public class Question5 {

	public static void main(String[] args) {
		MathOperation.add();

	}
}
