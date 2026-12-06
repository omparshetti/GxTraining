package Java_21_Features;

public class Formatted {

	public static void main(String[] args) {
		
		// formatted - is used when the text blocks contains placeholders like %s, %d, 
		// that need to be replaced dynamically at runtime.
		String message = """
				Hello, %s!
				Welcome to %s.
				""".formatted("Om","GalaxE");
		System.out.println(message);
		
	}

}
