package pack.FullStack.BasicAdvance.OOPS;

class Driver{
	public static void main (String[]args){
		
		// Object creation for type Car
		Car car1 = new Car("Rolls Royce", "Magenta", 5000.0);

		car1.detailOfCar();
		car1.e.detailOfEngine();
		car1.connectToEngine();
	}
}


