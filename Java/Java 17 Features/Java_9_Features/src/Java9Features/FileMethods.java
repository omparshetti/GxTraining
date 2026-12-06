package Java9Features;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileMethods {
	public static void main(String[] args) throws IOException {

		String fileContent = Files.readString(Paths.get("file.txt"));
		System.out.println(fileContent);
		
		Path filePath = Paths.get("file.txt");
		Path filePath2 = Paths.get("file2.txt");
		
		// returns boolean weather the two file contents are same or not.
		System.out.println(Files.isSameFile(filePath, filePath2)); 
		
		// mismatch will return the long value where the file contents is changes between two files.
		// this is java 11+ further version
		System.out.println(Files.mismatch(filePath, filePath2)) ;
	}
}
