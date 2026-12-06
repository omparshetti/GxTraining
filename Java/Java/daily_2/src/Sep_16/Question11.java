
//11.	Define a class Person with name and age attributes. 
//		Create a List<Person> and sort it by age. 
//		Use Collections.sort() and a custom comparator

package Sep_16;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class PersonQ11{
	public String name;
	public int age;
	
	PersonQ11(String name, int age){
		this.name=name;
		this.age=age;
	}
	
	public String toString() {
		return "Name : " + name + ", Age : " + age;
		
	}
}

public class Question11 {

	public static void main(String[] args) {
		
		List<PersonQ11> person = new ArrayList<>();
		
		person.add(new PersonQ11("Om",21));
		person.add(new PersonQ11("hi",40));
		person.add(new PersonQ11("hello",12));
		person.add(new PersonQ11("nice",52));
		person.add(new PersonQ11("thanks",3));
		
		// method 1
//		person.stream()
//		.sorted(Comparator.comparing(person2->person2.age))
//		.forEach(System.out::println);

		
		// Custom Comparator
		Comparator<PersonQ11> c = new Comparator<PersonQ11>() {


			@Override
			public int compare(PersonQ11 o1, PersonQ11 o2) {
				// TODO Auto-generated method stub
				return Integer.compare(o1.age, o2.age);
			};
			
			
		};
		
		// used Collections.sort
		Collections.sort(person,c);
		
		// Printing the persons -
		
		for(PersonQ11 p : person) {
			System.out.println(p);
		}

		

	}

}
