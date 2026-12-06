
// 3.	Write a java program to get file creation, last access and last modification time

package Sep_19;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;

public class Question3 {

	public static void main(String[] args) {

		Path path = Paths.get(
				"C:\\\\Users\\\\oparshetti\\\\OneDrive - GalaxE. Solutions, Inc\\\\Desktop\\\\Java\\\\Java\\\\daily_2\\\\src\\\\Sep_19\\\\Question1.txt");

		try {
			BasicFileAttributes attribute = Files.readAttributes(path, BasicFileAttributes.class);

			FileTime creationTime = attribute.creationTime();
			FileTime lastAccessTime = attribute.lastAccessTime();
			FileTime lastModifiedTime = attribute.lastModifiedTime();
			
			System.out.println("Creation Time : " + creationTime + ", LastAccessTime : " + lastAccessTime + ", Last Modified Time : " + lastModifiedTime);

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
