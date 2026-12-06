package Assesment_07_Oct;

public class Student {
	
	private int id;
	private String name;
	private int age;
	private String grade;
	
	public Student(int id, String name, int age, String grade) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.grade = grade;
	}
	
	public String toString() {
		return "Id : " + getId() + 
				", Name : " + getName() +
				", Age : " + age +
				", Grade : " + grade + ", \n";
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
