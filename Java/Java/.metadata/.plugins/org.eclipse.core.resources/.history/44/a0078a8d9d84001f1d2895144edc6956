package Assesment_07_Oct;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class StudentManagementSystem {

	protected void addStudent(int addId, String addName, int addAge, String addGrade){
		
		Student student = new Student(addId, addName, addAge, addGrade);
		
		try(BufferedWriter writer = new BufferedWriter(new FileWriter("student.txt", true))) {
			writer.write(student.toString());
            writer.newLine();
            System.out.println("Student added successfully.");

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	protected void updateStudent(int updateId, String updateName, int updateAge, String updateGrade) {
		
		List<Student> students = readStudentsFromFile();
		
		System.out.println(students.toString());
		boolean found = false;
		
		for(Student student : students) {
			if(student.getId() == updateId) {
				found = true;
				
				break;
			}
		}
		
		if (found == false) {
			System.out.println("Student not found!");
		} else {
			writeStudentsToFile(students);
			System.out.println("Student Updated Successfully!");
		}
		
	}
	
	protected void deleteStudent(int deleteId) {
        List<Student> students = readStudentsFromFile();
        boolean found = false;

        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (student.getId() == deleteId) {
                iterator.remove();
                found = true;
                break;
            }
        }

        if (found) {
            writeStudentsToFile(students);
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
		
	}
	
	protected void searchStudent(String search) {
		
		List<Student> students = readStudentsFromFile();
        boolean found = false;

        for (Student student : students) {
            if (student.getId() == Integer.parseInt(search) || student.getName().contains(search)) {
                System.out.println(student);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }

		
	}
	
	protected void displayStudents() {
		
		List<Student> students = readStudentsFromFile();
		
		if (students.isEmpty()) {
			
			System.out.println("Students List is Empty");
			
		} else {

			for(Student student : students) {
				System.out.println(student);
			}
		}
		
	}
	
	protected List<Student> readStudentsFromFile() {
		
		List<Student> student = new ArrayList<Student>();
		
		try(BufferedReader reader = new BufferedReader(new FileReader("student.txt"))){
			
			String line ;
			while((line = reader.readLine()) != null) {
				
//				System.out.println(line);
				String[] parts = line.split(",");
				
				
				if (parts.length == 4) {
					student.add(new Student(Integer.parseInt(parts[0]), parts[1], Integer.parseInt(parts[2]), parts[3]));
				}
					
				 
				
			}
			
			
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	
		
		return student;
	}
	
	protected void writeStudentsToFile(List<Student> students) {
		
		try(BufferedWriter writer = new BufferedWriter(new FileWriter("student.txt"))) {
			
			for(Student student : students) {
				
				writer.write(student.toString());
				
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	

}
