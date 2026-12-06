/*
Question: Design an employee management system where employees are stored and managed using collections. 
The system should allow adding, removing, and updating employee details, 
and it must include a functionality to retrieve the employees based on their performance ratings, 
prioritizing those with higher ratings. How will you implement the system using List and PriorityQueue, 
and how will you ensure the employees are efficiently managed?

Scenario:

You are tasked with developing an employee management system for a company. 
The system must store employees, including their ID, name, department, and performanceRating. 
Employees can be added, removed, and updated in the system. 
Additionally, the system should prioritize employees based on their performance ratings, 
allowing the company to quickly retrieve the top-performing employees. 
The system must also support displaying all employees in a specific department, 
sorted alphabetically by their name.

Steps to Implement:

Use a List for General Employee Storage:
Implement a List to store employee details (ID, name, department, and performanceRating).
Write methods to add, remove, and update employee details in the list, ensuring that employee IDs remain unique.
Use a PriorityQueue for Performance-Based Retrieval:
Implement a PriorityQueue to manage employees based on their performance ratings, 
where the employees with the highest ratings are prioritized.
Ensure the priority queue is updated when an employee’s rating changes or an employee is removed from the system.
Display Employees by Department:
Create a method to filter employees by department using the list, and sort them alphabetically by name.
Ensure that this functionality does not interfere with the PriorityQueue's structure, 
which focuses on performance ratings.
Handling Performance-Based Retrieval:
Implement functionality to retrieve the top-performing employees from the PriorityQueue.
Discuss the complexity of maintaining the PriorityQueue, 
especially when adding or updating employee ratings, and suggest strategies for keeping the retrieval efficient.

*/

package Assesment_4_Oct;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

public class EmployeeManagement {
	
	private List<Employee> employeeList;
	private PriorityQueue<Employee> employeeQueue;
	
	public EmployeeManagement() {
		employeeList = new ArrayList<Employee>();
		employeeQueue = new PriorityQueue<>(Comparator.comparingDouble(e -> -e.getPerformanceRating()));
	}

	protected void addEmployee(Employee employee) {
		
		employeeList.add(employee);
		employeeQueue.add(employee);
		
	}
	
	protected void removeEmployee(int removeId) {
		
		boolean found = false;
		for(Employee e : employeeList) {
			
			if(e.getId() == removeId) {
				employeeList.remove(e);
				System.out.println("Employee Removed Successfully!");
				found = true;
				break;
			}
		}
		
		if (found == false) {
			System.out.println("Employee not found!");
		}
		
		
	}
	
	protected void updateEmployee(int updateId, String newName, String newDepartment, double newRating) {
		
		boolean found = false;
		for(Employee e : employeeList) {
			if(e.getId() == updateId) {
				e.setName(newName);
				e.setDepartment(newDepartment);
				e.setPerformanceRating(newRating);
				
				System.out.println("Employee Updated SuccessFully!");
				found = true;
				break;
			}
		}
		
		if (!found) {
			System.out.println("Employee Not Found!");
		}
		
	}
	
	protected List<Employee> topPerfromingEmployees(int topPerformers) {
		
		List<Employee> topPerformers1 = new ArrayList<Employee>();
		
		Iterator<Employee> iterator = employeeQueue.iterator();
		
		while (iterator.hasNext() && topPerformers1.size()<topPerformers) {
			topPerformers1.add(iterator.next());
		}
		
		return topPerformers1;
	}
	
	protected List<Employee> employeesByDepartment(String dept) {
		List<Employee> departmentList = new ArrayList<Employee>();
		
		for(Employee e : employeeList) {
			if(e.getDepartment().equals(dept)) {
				departmentList.add(e);
			}
		}
		
		return departmentList;
	}
	
	protected void displayEmployee() {
		
		for(Employee e : employeeList) {
			System.out.println(e);
		}
		
	}
	
	

	
}
