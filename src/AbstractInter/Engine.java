package pack.AbstractInter;

public interface Engine {
	static final int price = 78_000; // By default all instance variables are static and final
	
	void start();
	void stop();
	void accelerate();
}

enum Numbers{
	NO_OF_DAYS_IN_A_WEEK(7);
	Numbers(int num){}
}

