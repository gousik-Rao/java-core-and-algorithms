package pack.Coupling;

interface Vehicle {
	void ride();
}

public class Mechanic {
	
	public static void main(String[] argsfdyr) {
		Mechanic mec = new Mechanic();
		Car car = new Car();
		Bike bike = new Bike();
		Truck truck = new Truck();
		
		mec.check(car);
		mec.check(bike);
		mec.check(truck);
	}
	
	public void check(Vehicle vehicle) {
		vehicle.ride();
	}
}

class Bike implements Vehicle{
	@Override
	public void ride() {
		System.out.println("Bike Riding");
	}
}

class Car implements Vehicle{
	@Override
	public void ride() {
		System.out.println("Car Riding");
	}
}

class Truck implements Vehicle{
	@Override
	public void ride() {
		System.out.println("Truck Riding");
	}
}