
// 4.	Write a Java program to read the contents of a file into a byte array.

package Sep_19;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;

public class Question4 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
//		Path path = Paths.get("C:\\\\Users\\\\oparshetti\\\\OneDrive - GalaxE. Solutions, Inc\\\\Desktop\\\\Java\\\\Java\\\\daily_2\\\\src\\\\Sep_19\\\\Question1.txt");
		
//		byte[] byteArray = Files.readAllBytes(path);
//		
//		System.out.println(Arrays.toString(byteArray));
		
//		byte arr[] = byteArray(path);
		
		File path = new File("C:\\\\Users\\\\oparshetti\\\\OneDrive - GalaxE. Solutions, Inc\\\\Desktop\\\\Java\\\\Java\\\\daily_2\\\\src\\\\Sep_19\\\\Question1.txt");
		
		try (FileInputStream fis = new FileInputStream(path)) {
			byte[] array = new byte[(int) path.length()];
			
			fis.read(array);
			for(byte i:array) {
				System.out.print((char)i);
			}
		}
	}
}
