package pack.AbstractInter;

public class NiceCar {
//	Data hiding !!
	private Engine engine;
	private Media player = new CarMedia();
	
	NiceCar(){
		engine = new PowerEngine();
	}
	
	NiceCar(Engine engine){
		this.engine = engine;
	}
//	Engine
	public void start() {
		engine.start();
	}
	public void stop() {
		engine.stop();
	}
	public void upgradeEngine(Engine engine) {
		this.engine = engine;
	}
//	Media
	public void startMusic() {
		player.start();
	}
	public void stopMusic() {
		player.stop();
	}
	
	
}
