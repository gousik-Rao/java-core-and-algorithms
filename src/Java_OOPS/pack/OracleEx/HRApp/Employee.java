package pack.OracleEx.HRApp;

public class Employee {
	
	private int idNumber; // 1 point
	private String name; // 1 point
	private double salary; // 1 point
	
	public Employee(int idNumber, String name, double salary) { // 5 points
		this.idNumber = idNumber;
		this.name = name;
		this.salary = salary;
	}
	// 3 points for getters and 3 points for setters
	public int getIdNumber() {
		return idNumber;
	}
	public void setIdNumber(int idNumber) {
		this.idNumber = idNumber;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	@Override
	public String toString() { // 5 points
		return "ID: " + getIdNumber()
				+ ", Name: " + getName()
				+ ", Salary: " + getSalary() + "\n";
	}
}
