package pack.FullStack.BasicAdvance.OOPS;

public class Gpay extends Polymorphism{

	// Constructor
	Gpay(){
		super();
		System.out.println("Gpay constructor");
	}
	int changeBalance() {
		Polymorphism p = new Polymorphism();
		int rt = p.amt + 10000;
		return rt;
	}
	
	void display() {
		System.out.println("Display");
	}
	
//	@Override
	void showBalance() {
		System.out.println(changeBalance());
	}
}
