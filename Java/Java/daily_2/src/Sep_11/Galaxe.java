package Sep_11;

public class Galaxe {

	int id;
	int age;
	String designation;

	public Galaxe(int id, int age, String designation) {
		this.id = id;
		this.age = age;
		this.designation = designation;
	}
	
	void displayinfo() {
		System.out.println("ID : " + id + ", Age : " + age + ", Designation : " + designation);
	}

//	// by using static

//	static int id;
//	static int age;
//	static String designation;
//
////	public Galaxe(int id, int age, String designation) {
////		Galaxe.id = 4596;
////		Galaxe.age = 21;
////		Galaxe.designation = "Associate Developer";
////	}
//	
//	static void displayinfo(int id, int age, String designation) {
//		System.out.println("ID : " + id + ", Age : " + age + ", Designation : " + designation);
//	}

	// using copy constructor

//	int id;
//	int age;
//	String designation;
//	String hobby="Drawing";
//
//	public Galaxe(int id, int age, String designation) {
//		this.id = id;
//		this.age = age;
//		this.designation = designation;
//	}
//	
//	// copy constructor
//	public Galaxe(Galaxe gx){
//		this.hobby = hobby;
//	}
//	
//	void displayinfo() {
//		System.out.println("ID : " + id + ", Age : " + age + ", Designation : " + designation + ", Hobby : " + hobby);
//	}

//	write a java program to create a class called Galaxe with a method called GetEmployee(). Create a subclass called Avaitor that overrides the GetEmployee() method to getAvaitor Employee.



}



