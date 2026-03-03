package pack.FullStack.BasicAdvance.OOPS;

class Engine {
	
	String type;
	String cc;
	String power;
	int stroke = 4;

	// Default Constructor
	Engine(){
	}
	
	// Parameterized Constructor
	Engine(String type , String cc, String power){
		this.type = type;
		this.cc = cc;
		this.power = power;
		System.out.println("Engine constructor");
	}

	// Engine details
	public void detailOfEngine(){
		System.out.println("Type  : " + this.type);
		System.out.println("CC    : " + this.cc);
		System.out.println("Power : " + this.power+"\n");
	}
}


