/*
Question : Design a file-based student management system that stores student records in a file 
and provides functionalities to retrieve, update, and delete student data. 
The system should also allow users to search for students based on certain criteria 
(e.g., by name or ID) and read/write the data efficiently using file handling mechanisms. 
How will you implement these file operations while ensuring the integrity of the student data?

Scenario:

You are tasked with developing a student management system that stores student information 
(such as ID, name, age, and grade) in a text file. 
The system should:

Create a new student record and write it to a file.
Update an existing student’s details.
Delete a student’s record from the file based on their ID.
Search for student records by either ID or a partial name match.
Display all student records stored in the file.
Steps to Implement:

Writing New Student Records:
Implement a method to create and add a new student record (ID, name, age, grade) to the file. 
The record should be appended to the file, ensuring no data is overwritten.
Make sure each student has a unique ID and validate before adding the record.
Updating an Existing Student’s Details:
Write a method to update an existing student’s record in the file by searching for the student based on their ID. 
After locating the record, modify the necessary details (e.g., name, age, or grade) 
and write the updated record back to the file.
Ensure that the file structure remains consistent after the update.
Deleting a Student’s Record:
Implement a method to delete a student’s record from the file based on their ID. 
This will involve reading the file, finding the student, and removing their details.
After deleting the record, ensure the file is rewritten without the deleted entry.
Searching for Students by ID or Name:
Write a method that allows users to search for students by ID or perform a partial name search. 
This requires reading through the file and displaying all matching records.
Ensure that both exact and partial matches return relevant results.
Displaying All Students:
Implement a feature to read and display all student records stored in the file, 
showing the data in a structured format.
*/


package Assesment_07_Oct;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		StudentManagementSystem sms = new StudentManagementSystem();
		
		int continueLoop = 1;
		
		do {
			
			System.out.println("Welcome to the Student Management System!");
			System.out.println("Enter your choice : ");
			System.out.println("1.Add Student \n2.Update Student \n3.Delete Student \n4.Search Student \n5.Display Students \n6.Exit");
			int choice = sc.nextInt();
			
			switch (choice) {
			case 1 :
				
				System.out.println("Enter Student Id : ");
				int addId = sc.nextInt();
				
				System.out.println("Enter Student Name : ");
				String addName = sc.next();
				
				System.out.println("Enter Student Age : ");
				int addAge = sc.nextInt();
				
				System.out.println("Enter Student Grade : ");
				String addGrade = sc.next();
				
				sms.addStudent(addId, addName, addAge,addGrade);
				
				break;
				
			case 2 : 
				System.out.println("Enter the Student's Id to update : ");
				int updateId = sc.nextInt();
				
				System.out.println("Enter New Name : ");
				String updateName = sc.next();
				
				System.out.println("Enter New Age : ");
				int updateAge = sc.nextInt();
				
				System.out.println("Enter New Grade : ");
				String updateGrade = sc.next();
				

				sms.updateStudent(updateId, updateName, updateAge, updateGrade);
				
				break;
			
			case 3 :
				
				System.out.println("Enter Student Id to Delete : ");
				int deleteId = sc.nextInt();
				
				sms.deleteStudent(deleteId);
				
				break;
			
			case 4 : 
				
				System.out.println("Enter Student Id or Partial Name to Search : ");
				String search = sc.next();
				
				sms.searchStudent(search);
				
				break;
				
			case 5 : 
				
				sms.displayStudents();
				
				break;
			
			case 6 :
				
				return;
				
			default:
				
				System.out.println("Enter valid input!");
				break;
			}
			
			System.out.println("Do You Want to Continue? 1.Yes 2.No");
			continueLoop = sc.nextInt();
			
		} while (continueLoop != 2);

	}

}
