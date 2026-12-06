
// 12.	Create a Comparator to sort a list of Employee objects first by their department 
//		and then by their salary in descending order.
//		Define the Employee class with name, department, and salary attributes.

package Sep_16;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Employee{
	String name;
	String department;
	int salary;
	
	Employee(String name, String department, int salary){
		
		this.name=name;
		this.department=department;
		this.salary=salary;
	}
	
	public String toString() {
		return "Name : " + name + ", Department : " + department + ", Salary : " + salary;
		
	}
}


public class Question12 {

	public static void main(String[] args) {
		
		List<Employee> emp = new ArrayList<Employee>();
		
		emp.add(new Employee("Om","IT",100000));
		emp.add(new Employee("Hi","CSE",40000));
		emp.add(new Employee("Hello","ENTC",80000));
		emp.add(new Employee("Nice","MECH",60000));
		emp.add(new Employee("Thanks","CIVIL",3000));
		
		emp.stream()
		.sorted(Comparator.comparing(employee -> employee.department))
		.forEach(System.out::println);;
		
		System.out.println();
		
		Comparator<Employee> cEmp = new Comparator<Employee>() {

			@Override
			public int compare(Employee o1, Employee o2) {
				// TODO Auto-generated method stub
				return Integer.compare(o1.salary, o2.salary);
			}
			
		};
		
		Collections.sort(emp, cEmp.reversed());
		
		for(Employee employee : emp) {
			System.out.println(employee);
		}

		
	}

}
