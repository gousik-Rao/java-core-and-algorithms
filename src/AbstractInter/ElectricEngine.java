package pack.AbstractInter;

public class ElectricEngine implements Engine {

	@Override
	public void start() {
		System.out.println("Start the Electric Engine");
	}

	@Override
	public void stop() {
		System.out.println("Stop the Electric Engine");
	}

	@Override
	public void accelerate() {
		System.out.println("Reduce Electric car speed");
	}
	
}
