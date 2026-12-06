package Sep_12;

abstract class Employee{
	abstract int calculateSalary();
	abstract void displayDetails();
}

class FullTimeEmployee extends Employee{
	
	private int noOfDaysWork = 25;
	private int oneDaySalary = 2000;
	private int salary;
	
	@Override
	int calculateSalary() {
		salary = noOfDaysWork*oneDaySalary;
		return salary;
	}

	@Override
	void displayDetails() {
		System.out.println("Full Time Employee OM has Salay : " + salary);
	}
	
}

class PartTimeEmployee extends Employee{

	private int noOfDaysWork = 30;
	private int oneDaySalary = 1000;
	private int salary;
	
	@Override
	int calculateSalary() {
		salary = noOfDaysWork*oneDaySalary;
		return salary;
	}

	@Override
	void displayDetails() {
		System.out.println("Part Time Employee OM has Salay : " + salary);
	}
	
}


public class Question10 {

	public static void main(String[] args) {
		Employee fullTime = new FullTimeEmployee();
		Employee partTime = new PartTimeEmployee();
		
		fullTime.calculateSalary();
		fullTime.displayDetails();
		
		partTime.calculateSalary();
		partTime.displayDetails();
	}

}
