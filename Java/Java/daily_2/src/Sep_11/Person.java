package Sep_11;

public class Person {
	
	private String name;
	private int age;
	private String address;
	
	// getter and setter method for name
	public void setName(String name) {
		this.name=name;
	}
	
	public String getName(){
		return name;
	}
	
	// getter and setter method for age
	public void setAge(int age) {
		this.age=age;
	}
	
	public int getAge() {
		return age;
	}
	
	// getter and setter method for address
	public void setAddress(String address) {
		this.address=address;
	}
	
	public String getAddress() {
		return address;
	}
	
	// display
	void display() {
		System.out.println("Name : " + name + ", Age : " +age + ", Address : " + address);
	}
}
