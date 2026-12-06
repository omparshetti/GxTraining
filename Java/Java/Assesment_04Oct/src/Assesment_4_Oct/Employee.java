package Assesment_4_Oct;

public class Employee {

	private int id;
	private String name;
	private String department;
	private double performanceRating;
	
	public Employee(int id, String name, String department, double performanceRating) {
		this.setId(id);
		this.setName(name);
		this.setDepartment(department);
		this.setPerformanceRating(performanceRating);
	}
	
	public String toString() {
		return "Employee Id : " + getId() + "\nEmployee Name : " + getName() + "\nDepartment : " + getDepartment() + "\nPerfromance rating : " + getPerformanceRating() + "\n";
	}

	// getters and setters
	public double getPerformanceRating() {
		return performanceRating;
	}

	public void setPerformanceRating(double performanceRating) {
		this.performanceRating = performanceRating;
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

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}
}
