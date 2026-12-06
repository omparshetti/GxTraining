
// 8.You are tasked with building a Java application that processes text files and performs various operations. 
//	 The program should follow these steps: Requirements:
//		1.	Read a Text File into Memory:
//			Read the contents of a large text file (e.g., document.txt) into memory.
//			Simulate a streaming operation by reading and processing chunks of the file (for example, read 1024 bytes at a time).
// 		2.	Filter and Modify the Data:
//			Once the data is stored in memory, process the contents:
//				Remove all vowels (a, e, i, o, u, both uppercase and lowercase) from the text.
//				Convert all text to uppercase after the vowels are removed.
//			Store the modified data for later use.
//		3.	Write the Processed Data to a New File:
//			Write the modified data to a new file called processed_document.txt.
//		4.	Merge Two Files:
//			Read another text file (appendix.txt) into memory.
//			Append the contents of appendix.txt to the end of processed_document.txt.
//		5.	File Property Operations:
//			After merging the files, display the following properties for all three files:
//				File Size: Print the size of document.txt, appendix.txt, and processed_document.txt.
//				Last Modified Date: Print the last modified date for all three files.
//		6.	Additional Task (Optional):
//			Compress the final merged file (processed_document.txt) and save it as compressed_document.gz.



package Sep_19;

import java.io.*;
import java.nio.file.*;
import java.nio.file.attribute.FileTime;
import java.util.*;
import java.util.zip.GZIPOutputStream;

public class Question8 {
    public static void main(String[] args) {
        String documentPath = "C:/Users/oparshetti/OneDrive - GalaxE. Solutions, Inc/Desktop/Java/Java/daily_2/src/Sep_19/Question8/document.txt"; 
        String appendixPath = "C:/Users/oparshetti/OneDrive - GalaxE. Solutions, Inc/Desktop/Java/Java/daily_2/src/Sep_19/Question8/appendix.txt"; 
        String processedDocumentPath = "C:/Users/oparshetti/OneDrive - GalaxE. Solutions, Inc/Desktop/Java/Java/daily_2/src/Sep_19/Question8/processed_document.txt"; 
        String compressedDocumentPath = "C:/Users/oparshetti/OneDrive - GalaxE. Solutions, Inc/Desktop/Java/Java/daily_2/src/Sep_19/Question8/compressed_document.gz"; 

        try {
        	
            //Read the text file into memory in chunks
            StringBuilder contentBuilder = new StringBuilder();
            try (BufferedReader reader = Files.newBufferedReader(Paths.get(documentPath))) {
                char[] buffer = new char[1024];
                int bytesRead;
                while ((bytesRead = reader.read(buffer)) != -1) {
                    contentBuilder.append(buffer, 0, bytesRead);
                }
            }

            //Filter and modify the data
            String content = contentBuilder.toString();
            String modifiedContent = content.replaceAll("[aeiouAEIOU]", "").toUpperCase();

            //Write the processed data to a new file
            Files.write(Paths.get(processedDocumentPath), modifiedContent.getBytes());

            //Merge two files
            List<String> appendixLines = Files.readAllLines(Paths.get(appendixPath));
            try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(processedDocumentPath), StandardOpenOption.APPEND)) {
                for (String line : appendixLines) {
                    writer.newLine();
                    writer.write(line);
                }
            }

            //Display file properties
            displayFileProperties(documentPath, "document.txt");
            displayFileProperties(appendixPath, "appendix.txt");
            displayFileProperties(processedDocumentPath, "processed_document.txt");

            //Compress the final merged file (optional)
            compressFile(processedDocumentPath, compressedDocumentPath);

        } catch (IOException e) {
            System.err.println("Error processing the files: " + e.getMessage());
        }
    }

    private static void displayFileProperties(String filePath, String fileName) throws IOException {
        Path path = Paths.get(filePath);
        long fileSize = Files.size(path);
        FileTime lastModifiedTime = Files.getLastModifiedTime(path);
        System.out.println(fileName + " - Size: " + fileSize + " bytes, Last Modified: " + lastModifiedTime);
    }

    private static void compressFile(String sourceFilePath, String destinationFilePath) {
        try (FileInputStream fis = new FileInputStream(sourceFilePath);
             FileOutputStream fos = new FileOutputStream(destinationFilePath);
             GZIPOutputStream gzipOS = new GZIPOutputStream(fos)) {
            byte[] buffer = new byte[1024];
            int len;
            while ((len = fis.read(buffer)) != -1) {
                gzipOS.write(buffer, 0, len);
            }
        } catch (IOException e) {
            System.err.println("Error compressing the file: " + e.getMessage());
        }
    }
}

