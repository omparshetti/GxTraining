package Sep_12;

abstract class Utility {
	static void printInfo() {
		System.out.println("Printing info of Utility");
	}
}

class StringUtil extends Utility {}

public class Question9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Utility info = new StringUtil();
		info.printInfo();
	}

}
