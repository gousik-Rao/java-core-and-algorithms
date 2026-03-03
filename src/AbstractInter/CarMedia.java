package pack.AbstractInter;

public class CarMedia implements Media{

	@Override
	public void start() {
		System.out.println("Playing Rock song");
	}

	@Override
	public void stop() {
		System.out.println("Paused the song");
	}
	
}
