package Sep_12;


interface Printer{
	void printDetails();
}

class Document implements Printer {

	@Override
	public void printDetails() {
		
		System.out.println("This is a Document which implements the Printer Class");
		
	}
	
}

public class Question4 {

	public static void main(String[] args) {
		Printer document = new Document();
		document.printDetails();

	}
}
