package pack.OracleEx.HRApp;

import java.util.ArrayList;

public class Department {
	
	private String deptName; // 1 point
	private ArrayList<Employee> empList = new ArrayList<>(); // 5 points
	
	public Department(String deptName) { // 5 points
		this.deptName = deptName;
	}

	public void addEmp(Employee details) { // 5 points
		if(numOfEmp() < 10) // 5 points
			empList.add(details);
		else 
			System.out.println("Reached Limit!");
	}
//	Name setter
	public void setdeptName(String deptName) { // 1 point
		this.deptName = deptName;
	}
	// Name getter
	public String getDeptName() {
		return deptName;
	}
	public ArrayList<Employee> getEmpList() {
		return empList;
	}
	
	public int numOfEmp() { // 5 points
		return empList.size();
	}
	
	public String findEmp(int idNumber) { // 5 points
		for(Employee detail : empList) {
			if(detail.getIdNumber() == idNumber)
				return detail.getName() + ", " + detail.getIdNumber() + ", " + detail.getSalary();
		}
		return "Employee not found";
	}
	
	public double totalSalary() { // 5 points
		double salary = 0;
		for(Employee detail : empList) {
			salary += detail.getSalary();
		}
		return salary;
	}
	
	public double averageSalary() { // 5 points
		return totalSalary() / empList.size();
	}
	@Override
	public String toString() {
		return deptName;
	}
}





















