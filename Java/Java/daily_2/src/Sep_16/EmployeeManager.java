
//	You are working on a system that needs to manage a collection of EmployeeNew objects.
//	Each EmployeeNew has a unique ID, a name, and a department. 
//	Your task is to implement a class EmployeeManager that manages these employees using Java collections.
//	Specifically, you need to:
//	1.	Add new employees to the system.
//	2.	Remove employees by their ID.
//	3.	Update an employee's information by their ID.
//	4.	Find employees by their department.
//	5.	List all employees.

package Sep_16;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class EmployeeNew {
    private int id;
    private String name;
    private String department;

    public EmployeeNew(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employee {" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}

public class EmployeeManager {
    private List<EmployeeNew> employees;

    public EmployeeManager() {
        this.employees = new ArrayList<>();
    }

    // 1. Add new employees to the system
    public void addEmployee(EmployeeNew employee) {
        employees.add(employee);
    }

    // 2. Remove employees by their ID
    public void removeEmployeeById(int id) {
        employees.removeIf(employee -> employee.getId() == id);
    }

    // 3. Update an employee's information by their ID
    public void updateEmployeeById(int id, String newName, String newDepartment) {
        for (EmployeeNew employee : employees) {
            if (employee.getId() == id) {
                employee.setName(newName);
                employee.setDepartment(newDepartment);
                break;
            }
        }
    }

    // 4. Find employees by their department
    public List<EmployeeNew> findEmployeesByDepartment(String department) {
        return employees.stream()
                .filter(employee -> employee.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    // 5. List all employees
    public List<EmployeeNew> listAllEmployees() {
        return new ArrayList<>(employees);
    }

    public static void main(String[] args) {
        EmployeeManager manager = new EmployeeManager();

        // Adding employees
        manager.addEmployee(new EmployeeNew(1, "Sam", "HR"));
        manager.addEmployee(new EmployeeNew(2, "Om", "Developer"));
        manager.addEmployee(new EmployeeNew(3, "Kavya", "Manager"));

        // Listing all employees
        System.out.println("All Employees:");
        manager.listAllEmployees().forEach(System.out::println);

        // Finding employees by department
        System.out.println("\nEmployees in Developer:");
        manager.findEmployeesByDepartment("Developer").forEach(System.out::println);

        // Updating an employee's information
        manager.updateEmployeeById(2, "NewMan", "Product");

        // Listing all employees after update
        System.out.println("\nAll Employees after update:");
        manager.listAllEmployees().forEach(System.out::println);

        // Removing an employee by ID
        manager.removeEmployeeById(1);

        // Listing all employees after removal
        System.out.println("\nAll Employees after removal:");
        manager.listAllEmployees().forEach(System.out::println);
    }
}














//class EmployeePB{
//	int id;
//	String name;
//	String department;
//	
//	EmployeePB(int id, String name, String department){
//		this.id=id;
//		this.name=name;
//		this.department=department;
//	}
//	
//	public EmployeePB() {
//		this.id=id;
//		this.name=name;
//		this.department=department;
//	}
//
//	public String toString() {
//		return "EmployeeNew Id : "+ id + ", EmployeeNew Name : "+ name + ", Department : "+ department;
//	}
//}
//
//public class EmployeeManager {
//	
//	public static void main(String[] args) {
//		
//		Scanner sc = new Scanner(System.in);
//		
//		while(true) {
//		ArrayList<EmployeePB> employee = new ArrayList<EmployeePB>();
//		System.out.println("1. Add EmployeeNew");
//		System.out.println("2. Remove EmployeeNew");
//		System.out.println("3. Update EmployeeNew");
//		System.out.println("4. Find EmployeeNew");
//		System.out.println("5. List all Employees");
//		
//		System.out.println("Enter your Choice : ");
//		int choice = sc.nextInt();
//		
//		int b = 1;
//		while(b!=2) {
//		switch(choice) {
//		case 1:
//			AddEmployee(employee);
//			break;
//		case 2:
//			RemoveEmployee(employee);
//			break;
//		default:
//			System.out.println("Enter valid input!");
//		}
//		System.out.println("Do you want to continue? 1.Yes 2.No");
//		b = sc.nextInt();
//		}
//		}
//
//	}
//
//	private static ArrayList<EmployeePB> AddEmployee(ArrayList<EmployeePB> employee) {
//		Scanner sc = new Scanner(System.in);
//		
//		ArrayList<EmployeePB> list = new ArrayList<EmployeePB>();
//		
//		System.out.print("Enter EmployeeNew Id : ");
//		int id = sc.nextInt();
//		
//		System.out.print("Enter EmployeeNew Name : ");
//		String name = sc.next();
//		
//		System.out.print("Enter EmployeeNew Department : ");
//		String dept = sc.next();
//		
//		employee.add(new EmployeePB(id,name,dept));
//		
//		return list;
//		
//		
//	}
//	
//	private static void RemoveEmployee(ArrayList<EmployeePB> employee) {
//		Scanner sc = new Scanner(System.in);
//		
////		System.out.print("Enter the EmployeeNew's Id to remove EmployeeNew : ");
////		int id = sc.nextInt();
////		
//		System.out.println(employee);
//		EmployeePB details = new EmployeePB();
//		System.out.println(details.id);
//		
//		
//	}
//
//}
