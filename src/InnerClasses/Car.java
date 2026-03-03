package pack.FullStack.Advanced.InnerClasses;

public class Car {
	private String brand;
	Car(String brand){
		this.brand = brand;
	}
	
//	Inner class
	class Engine {
		void start() {
			System.out.println("Starting " + brand + " Engine");
		}
	}
	public static void main(String[] pqrs) {
		Car rollsRoyce = new Car("Rolls Royce");
		Engine v4 = rollsRoyce.new Engine();
		
		v4.start();
	}
}
