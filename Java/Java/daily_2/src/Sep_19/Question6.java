
// 6.Task: Write a Java program that reads text data from a file named input.txt and performs the following operations:
//		Read the Text File: Load the contents of input.txt into memory.
//		Find Unique Words: Extract all unique words from the text (case-insensitive).
//		Count Word Occurrences: Count how many times each word appears in the text.
//		Find the Most Frequent Word: Identify the word with the highest occurrence.
//		Display Results: Print the unique words, their occurrences, and the most frequent word to the console.


package Sep_19;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Question6 {
    public static void main(String[] args) {
        String fileName = "Question1.txt";
        Map<String, Integer> wordCount = new HashMap<>();
        Set<String> uniqueWords = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] words = line.split("\\W+");
                for (String word : words) {
                    if (!word.isEmpty()) {
                        word = word.toLowerCase();
                        uniqueWords.add(word);
                        wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
        }

        System.out.println("Unique words and their occurrences:");
        for (String word : uniqueWords) {
            System.out.println(word + ": " + wordCount.get(word));
        }

        String mostFrequentWord = null;
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            if (entry.getValue() > maxCount) {
                mostFrequentWord = entry.getKey();
                maxCount = entry.getValue();
            }
        }

        System.out.println("\nMost frequent word: " + mostFrequentWord + " (occurrences: " + maxCount + ")");
    }
}
