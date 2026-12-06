
// 2.	Write a Java program that serializes a Student object to a file 
//		and then deserializes it back into an object using ObjectInputStream. 
//		The Student class should contain fields like name, age, and grade.

package Sep_19;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Student implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String name;
	private int age;
	private String grade;

//	public Student(String string, int i, String string2) {
//		// TODO Auto-generated constructor stub
//	}

	Student(String name, int age, String grade) {
		this.name = name;
		this.age = age;
		this.grade = grade;
	}

	String getName() {
		return name;
	}

	int getAge() {
		return age;
	}

	String getGrade() {
		return grade;
	}

	void setName(String name) {
		this.name = name;
	}

	void setAge(int age) {
		this.age = age;
	}

	void setGrade(String grade) {
		this.grade = grade;
	}

	public String toString() {
		return "Name : " + name + ", Age : " + age + ", Grade : " + grade;
	}
}

public class Question2 {

	public static void main(String[] args) {

		Student student = new Student("Om", 21, "A");

		// Serializing student object that means we are converting object to the byte
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student"))) {

			oos.writeObject(student);
			System.out.println("Created Object student into byte, it is Serialized");

		} catch (IOException e) {

		}

		// Deserializing Student to convert it from byte to object
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student"))) {

			try {
				Student deserializedStudent = (Student) ois.readObject();
				System.out.println(deserializedStudent);
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
