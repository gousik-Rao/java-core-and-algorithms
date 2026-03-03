package pack.FullStack.BasicAdvance.JavaEight;

import java.util.ArrayList;

public class Streamss {
	public static void main(String[] args) {
		ArrayList<Details> details = new ArrayList<>();
		
		details.add(new Details(26, 100000, "Nandy"));
		details.add(new Details(43, 2000000, "Morgan Stark"));
		details.add(new Details(32, 150000, "Natasha Romanoff"));
		details.add(new Details(75, 400000, "Steve Rogers"));
		details.add(new Details(45, 150000, "Clint Barton"));
		details.add(new Details(50, 650000, "Bruce Banner"));
		
		System.out.println(details);
//		Using streams API
		details.stream()
		.filter(get -> get.salary >= 400000)
		.forEach(get1 -> System.out.println("Name: " + get1.name + " Age: " + get1.age + " Salary: " + get1.salary));
	}
}

class Details {
	int age;
	double salary;
	String name;
	
	public Details(int age, double salary, String name) {
		super();
		this.age = age;
		this.salary = salary;
		this.name = name;
	}
	
	@Override
	public String toString() {
		return "Name: " + name + " Age: " + age + " Salary: " + salary + "\n";
	}
}