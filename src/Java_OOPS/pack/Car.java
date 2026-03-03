package pack.FullStack.BasicAdvance.OOPS;

class Car {
	
	String name; 
	String colour;
	double price;
	
	// Object creation for type Engine
	Engine e = new Engine("Diesel","1500","400"); // Early instantiation or Composition

	// Default constructor
//	Car(){
//
//	}
	
	// Parameterized constructor
	Car (String name, String colour, double price){
		this.name = name;
		this.colour = colour;
		this.price = price;
		System.out.println("Car constructor\n");

	}
	
	// Car details
	public void detailOfCar() {
		System.out.println("Name  : " + name);
		System.out.println("Color : " + colour);
		System.out.println("Price : " + price + "\n");
	}
	
	public void connectToEngine() {
		e.detailOfEngine();
		System.out.println("\nConnected");
	}
}

