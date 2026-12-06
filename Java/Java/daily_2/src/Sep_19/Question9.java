
//9. Write a Java program that manages a text file containing a list of books with the following functionalities:
//	1.	Create a New File: Create a text file named books.txt and write the following predefined data to it, with each entry on a new line:
//		FORMAT:
//			Title: The Great Gatsby; Author: F. Scott Fitzgerald; Year: 1925
//			Title: To Kill a Mockingbird; Author: Harper Lee; Year: 1960
//			Title: 1984; Author: George Orwell; Year: 1949
//			Title: Moby Dick; Author: Herman Melville; Year: 1851
//			Title: War and Peace; Author: Leo Tolstoy; Year: 1869
//	2.	Append More Books: Append additional predefined book entries to the books.txt file.
//	3.	Read and Display Content: Read the content of the file and display it on the console in a structured format, showing each book's details neatly.
//	4.	Search for a Book: Implement a method to search for books by title and return all matching entries. You should also count the total number of books in the file.
// 	5.	Count Authors: Count the number of unique authors in the file and display the result.
//	6.	Backup the File: Before performing any deletions, create a backup of the books.txt file in a specified backup directory, using a unique name (e.g., books_backup_[timestamp].txt).
//	7.	Delete Specific Entries: Remove specific book entries based on their titles (you can use a predefined list of titles to delete), and then rewrite the remaining books to the original file.
//	8.	Exception Handling: Ensure that all file operations are wrapped in try-catch blocks to handle potential exceptions gracefully.
//	9.	Logging: Implement a simple logging mechanism that logs each operation performed (e.g., creation, append, read, delete) to a separate log file named file_operations.log, including timestamps.
//	10.	Summary Report: At the end of the program, generate and save a summary report as summary_report.txt containing:
//		Total number of books processed.
//		Total number of unique authors.
//		List of deleted book titles.


package Sep_19;
import java.io.*;
import java.nio.file.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

public class Question9 {
    private static final String booksFile = "C:/Users/oparshetti/OneDrive - GalaxE. Solutions, Inc/Desktop/Java/Java/daily_2/src/Sep_19/Question9/books.txt";
    private static final String BACKUP_DIR = "C:/Users/oparshetti/OneDrive - GalaxE. Solutions, Inc/Desktop/Java/Java/daily_2/src/Sep_19/Question9/backup";
    private static final String LOG_FILE = "C:/Users/oparshetti/OneDrive - GalaxE. Solutions, Inc/Desktop/Java/Java/daily_2/src/Sep_19/Question9/file_operations.log";
    private static final String SUMMARY_REPORT = "C:/Users/oparshetti/OneDrive - GalaxE. Solutions, Inc/Desktop/Java/Java/daily_2/src/Sep_19/Question9/summary_report.txt";

    public static void main(String[] args) {
        try {
            createNewFile();
            appendMoreBooks();
            readAndDisplayContent();
            searchForBook("1984");
            countAuthors();
            backupFile();
            deleteSpecificEntries(Arrays.asList("1984", "Moby Dick"));
            generateSummaryReport();
        } catch (IOException e) {
            log("Error: " + e.getMessage());
        }
    	

    }

    private static void createNewFile() throws IOException {
        List<String> books = Arrays.asList(
            "Title: The Great Gatsby; Author: F. Scott Fitzgerald; Year: 1925",
            "Title: To Kill a Mockingbird; Author: Harper Lee; Year: 1960",
            "Title: 1984; Author: George Orwell; Year: 1949",
            "Title: Moby Dick; Author: Herman Melville; Year: 1851",
            "Title: War and Peace; Author: Leo Tolstoy; Year: 1869"
        );
        Files.write(Paths.get(booksFile), books);
        log("Created new file with initial book entries.");
    }

    private static void appendMoreBooks() throws IOException {
        List<String> moreBooks = Arrays.asList(
            "Title: The Catcher in the Rye; Author: J.D. Salinger; Year: 1951",
            "Title: Pride and Prejudice; Author: Jane Austen; Year: 1813"
        );
        Files.write(Paths.get(booksFile), moreBooks, StandardOpenOption.APPEND);
        log("Appended more book entries.");
    }

    private static void readAndDisplayContent() throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(booksFile));
        System.out.println("Books in the file:");
        for (String line : lines) {
            System.out.println(line);
        }
        log("Read and displayed content of the file.");
    }

    private static void searchForBook(String title) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(booksFile));
        List<String> matchingBooks = lines.stream()
            .filter(line -> line.contains("Title: " + title))
            .collect(Collectors.toList());

        System.out.println("Search results for \"" + title + "\":");
        for (String book : matchingBooks) {
            System.out.println(book);
        }
        System.out.println("Total books found: " + matchingBooks.size());
        log("Searched for book with title \"" + title + "\".");
    }

    private static void countAuthors() throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(booksFile));
        Set<String> authors = lines.stream()
            .map(line -> line.split(";")[1].trim().substring(8))
            .collect(Collectors.toSet());

        System.out.println("Total unique authors: " + authors.size());
        log("Counted unique authors.");
    }

    private static void backupFile() throws IOException {
        Files.createDirectories(Paths.get(BACKUP_DIR));
        String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        Path backupPath = Paths.get(BACKUP_DIR, "books_backup_" + timestamp + ".txt");
        Files.copy(Paths.get(booksFile), backupPath);
        log("Created backup of the file.");
    }

    private static void deleteSpecificEntries(List<String> titlesToDelete) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(booksFile));
        List<String> remainingBooks = lines.stream()
            .filter(line -> titlesToDelete.stream().noneMatch(line::contains))
            .collect(Collectors.toList());

        Files.write(Paths.get(booksFile), remainingBooks);
        log("Deleted specific book entries: " + titlesToDelete);
    }

    private static void generateSummaryReport() throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(booksFile));
        Set<String> authors = lines.stream()
            .map(line -> line.split(";")[1].trim().substring(8))
            .collect(Collectors.toSet());

        List<String> summary = new ArrayList<>();
        summary.add("Total number of books processed: " + lines.size());
        summary.add("Total number of unique authors: " + authors.size());
        summary.add("List of deleted book titles: 1984, Moby Dick");

        Files.write(Paths.get(SUMMARY_REPORT), summary);
        log("Generated summary report.");
    }

    private static void log(String message) {
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(LOG_FILE), StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
            writer.write(timestamp + " - " + message);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error logging message: " + e.getMessage());
        }
    }
}

