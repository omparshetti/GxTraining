
// 7.You are tasked with developing a Java program that performs multiple file handling operations for a student records management system. The operations should include:
//		1.Reading from an input file:
//		  The file contains student records in the following format:
//		  StudentID, Name, Grade
//		2.Writing to an output file:
//		  Write the sorted student records (sorted by Grade in descending order) to an output file in the same format.
// 		3.Calculating the average grade:
//		  Calculate the average grade of all students and append this information at the end of the output file.
//		4.File Append Operation:
//		  After calculating the average grade, check if any student has a grade below the average. Append a line to the output file 
//		  indicating how many students are below the average, with the following format:
//		  Format: Number of students below average: X
// 		5.Exception Handling:
//		  Ensure the program handles exceptions properly for scenarios like the file not found, input format mismatch, or any file-related I/O errors.

package Sep_19;

import java.io.*;
import java.util.*;

class StudentQ7 {
	String studentID;
	String name;
	double grade;

	StudentQ7(String studentID, String name, double grade) {
		this.studentID = studentID;
		this.name = name;
		this.grade = grade;
	}
}

public class Question7 {
	public static void main(String[] args) {
		String inputFileName = "C:/Users/oparshetti/OneDrive - GalaxE. Solutions, Inc/Desktop/Java/Java/daily_2/src/Sep_19/input.txt";
		String outputFileName = "C:/Users/oparshetti/OneDrive - GalaxE. Solutions, Inc/Desktop/Java/Java/daily_2/src/Sep_19/output.txt";
		List<StudentQ7> students = new ArrayList<>();

		// Reading from the input file
		try (BufferedReader br = new BufferedReader(new FileReader(inputFileName))) {
			String line;
			while ((line = br.readLine()) != null) {
				String[] parts = line.split(",");
				if (parts.length == 3) {
					String studentID = parts[0].trim();
					String name = parts[1].trim();
					double grade = Double.parseDouble(parts[2].trim());
					students.add(new StudentQ7(studentID, name, grade));
				}
			}
		} catch (FileNotFoundException e) {
			System.err.println("Input file not found: " + e.getMessage());
			return;
		} catch (IOException e) {
			System.err.println("Error reading the file: " + e.getMessage());
			return;
		} catch (NumberFormatException e) {
			System.err.println("Invalid grade format: " + e.getMessage());
			return;
		}

		// Sorting students by grade in descending order
		students.sort((s1, s2) -> Double.compare(s2.grade, s1.grade));

		// Writing sorted student records to the output file
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(outputFileName))) {
			for (StudentQ7 student : students) {
				bw.write(student.studentID + ", " + student.name + ", " + student.grade);
				bw.newLine();
			}

			// Calculating the average grade
			double totalGrades = 0;
			for (StudentQ7 student : students) {
				totalGrades += student.grade;
			}
			double averageGrade = totalGrades / students.size();
			bw.write("Average grade: " + averageGrade);
			bw.newLine();

			// Counting students below average grade
			long belowAverageCount = students.stream().filter(s -> s.grade < averageGrade).count();
			bw.write("Number of students below average: " + belowAverageCount);
			bw.newLine();
		} catch (IOException e) {
			System.err.println("Error writing to the file: " + e.getMessage());
		}
	}
}
