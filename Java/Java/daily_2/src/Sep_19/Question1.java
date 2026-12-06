
// 1.	write a java program that reads a text file using FileInputStream and 
//		counts the number of vowels (a,e,i,o,u) in the file. the file path should be provided by the user.

package Sep_19;

import java.io.FileInputStream;
import java.io.IOException;

public class Question1 {

	public static void main(String[] args) {
		int count = 0;
		char ch;
		try (FileInputStream fin = new FileInputStream("C:\\Users\\oparshetti\\OneDrive - GalaxE. Solutions, Inc\\Desktop\\Java\\Java\\daily_2\\src\\Sep_19\\Question1.txt")) {
			
			while ((ch = (char) fin.read()) != (char) -1) {
		            System.out.print(ch); 
		            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
		            	count++;
		            }
			  }
			  System.out.print("\n"+count);

		} catch(IOException e) {
			e.printStackTrace();
		}


	}

}
