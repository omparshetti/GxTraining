package Assesment_4_Oct;

import java.util.List;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		EmployeeManagement em = new EmployeeManagement();
		
		Scanner sc = new Scanner(System.in);
		
		int continueChoice = 1;
		
		do {
			System.out.println("Welcome to Employee Management System!");
			System.out.println("1.Add Employee \n2.Remove Employee \n3.Update Employee \n4.Top Performing Employee \n5.Get Employees by Department \n6.Display Employee \n7.Exit");
			int choice = sc.nextInt();
			
			switch (choice) {
			case 1:
				System.out.println("Enter ID : ");
				int id = sc.nextInt();
				
				System.out.println("Enter Name : ");
				String name = sc.next();
				
				System.out.println("Enter Department : ");
				String department = sc.next();
				
				System.out.println("Enter Performance Rating : ");
				double rating = sc.nextDouble();
				
				em.addEmployee(new Employee(id, name, department, rating));
				
				break;

			case 2 :
				
				System.out.println("Enter Employee id to remove : ");
				int removeId = sc.nextInt();
				
				em.removeEmployee(removeId);
				
				break;
				
			case 3 :
				
				System.out.println("Enter Id of the Employee to update : ");
				int updateId = sc.nextInt();
				
				System.out.println("Enter New name : ");
				String newName = sc.next();
				
				System.out.println("Enter New Department : ");
				String newDepartment = sc.next();
				
				System.out.println("Enter New Performance Rating : ");
				double newRating = sc.nextDouble();
				
				em.updateEmployee(updateId, newName, newDepartment, newRating);
				
				break;
				
			case 4 : 
				System.out.println("Enter number of top preformers : ");
				int topPerformers = sc.nextInt();
				
				List<Employee> top = em.topPerfromingEmployees(topPerformers);
				System.out.println("Top Performers : " + top);
				
				break;
				
			case 5 : 
				System.out.println("Enter the Department : ");
				String dept = sc.next();
				List<Employee> departmentEmployees = em.employeesByDepartment(dept);
				System.out.println("Employees in " + dept + " department : " + departmentEmployees);
				
				break;
				
			case 6 :
				
				em.displayEmployee();
				
				break;
			
			case 7 :
				
				System.out.println("Exited Successfully!");
				return;
				
				
			default:
				System.err.println("Enter the valid choice!");
				
				break;
			}
			
			System.out.println("Do you want to Continue? 1.Yes 2.No");
			continueChoice = sc.nextInt();
			
		} while (continueChoice!=2);
		
		sc.close();
	}

}
