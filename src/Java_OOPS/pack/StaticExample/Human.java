package pack.StaticExample;

public class Human {
	
	int age;
	String name;
	int salary;
	boolean married;
	static long population;
	
	static void message() {
		System.out.println(population);
		System.out.println("Hello World");
		//this.age;    //We can't use this inside static stuff
	}
	public Human(int age,String name,int salary,boolean married) {
		this.age = age;
		this.name = name;
		this.salary = salary;
		this.married = married;
		
		Human.population += 1;
	}

}
