package pack.FullStack.BasicAdvance.OOPS;

public class Paytm extends Polymorphism{
	public void in() {
		System.out.println();
	}
	// Constructor
	public Paytm() {
		System.out.println("Paytm constructor");
	}
	
	int changeBalance() {
		Polymorphism p = new Polymorphism();
		int rt = p.amt - 10;
		return rt;
	}
	
	public void second() {
		System.out.println(10);
	}
//	@Override
//	void showBalance() {
//		System.out.println(changeBalance());
//	}
}
