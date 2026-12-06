
// 5.	Write a Java program to find the longest word in a text file.

package Sep_19;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Question5 {
    public static void main(String[] args) {
        String filePath = "C:\\\\\\\\Users\\\\\\\\oparshetti\\\\\\\\OneDrive - GalaxE. Solutions, Inc\\\\\\\\Desktop\\\\\\\\Java\\\\\\\\Java\\\\\\\\daily_2\\\\\\\\src\\\\\\\\Sep_19\\\\\\\\Question1.txt";
        String longestWord = "";
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] words = line.split("\\s+");
                for (String word : words) {
                    if (word.length() > longestWord.length()) {
                        longestWord = word;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        System.out.println("The longest word is: " + longestWord);
    }
}
