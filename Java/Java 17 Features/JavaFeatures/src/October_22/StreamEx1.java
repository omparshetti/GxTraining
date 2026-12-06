package October_22;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class People{
	
	String name;
	int age;
	String email;
	private Optional<String> description;
		
	public People(String name, int age, String email, Optional<String> description) {
		this.name = name;
		this.age = age;
		this.email = email;
		this.description = Optional.empty();
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Optional<String> getDescription() {
		return description;
	}

	public void setDescription(String des) {
		this.description = Optional.ofNullable(des); // allow null
	}
	
	public String toString(){
		return "Name : " + name + ", Age : " + age + ", Email : " + email + ", Description : " + description;
	}
}

public class StreamEx1 {

	public static void main(String[] args) {
		
		People peoples = new People(null, 0, null, null);
		
//		peoples.setDescription(null);
		
		List<People> people = new ArrayList<People>();
		people.add(new People("Om", 21,"om@galaxe.com", null));
		people.add(new People("Rohit", 10, "rohit@galaxe.com", null));
		people.add(new People("Virat", 39, "virat@galaxe.com", null));
		
		System.out.println("People eligible for vote - ");
		people.stream().filter(i->i.age>18).toList().forEach(System.out::println);
		
		System.out.println("\nSorting by age - ");
		people.stream().sorted((o1, o2) -> Integer.compare(o1.getAge(), o2.getAge())).forEach(System.out::println);
	}

}
