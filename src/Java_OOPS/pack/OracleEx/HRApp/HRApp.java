package pack.OracleEx.HRApp;

public class HRApp {
	
	public static void main(String[] args) { // 2 points
		System.out.println("HR App Starts\n");
		
		Department dept1 = new Department("Education");

		Employee emp1 = new Employee(104, "Winston", 100_000);
		Employee emp2 = new Employee(103, "John Wick", 34_56_000);
		Employee emp3 = new Employee(102, "Jardani", 3_59_000);

		dept1.addEmp(emp1);
		dept1.addEmp(emp2);
		dept1.addEmp(emp3);
		dept1.addEmp(new Employee(101, "Jackson", 59_000));

		for(Employee emp: dept1.getEmpList()) {
			System.out.print(emp);
		}
		System.out.println("\nTotal Salary: " + dept1.totalSalary());
		System.out.println("Average Salary: " + dept1.averageSalary());
	
		System.out.println("\nEmployee Details\n" + dept1.findEmp(101));
	}
}
