package pack.FullStack.BasicAdvance.OOPS;

public class Main extends Paytm{
	
	public static void main(String[] arg) {
		
//		Interfaces2 m = new Interfaces2();
		
		
		
		// Gpay object of type Polymorphism
		Polymorphism p = new Polymorphism();
		
		p.in();
		
		p = new Paytm();
		
		p.in();
		
		// Gpay object of type Gpay
//		Gpay g = new Gpay();
//		g.showBalance();
//		g.display();
//		
//		Polymorphism gh = g;
//		gh.showBalance();
//		
//		gh = new Paytm();
		
		
		
		// Paytm object of type Polymorphism
//		Polymorphism p1 = new Paytm();

		// Polymorphism object of type Polymorphism
//		Polymorphism p2 = new Polymorphism();
		
//		if(p1 instanceof Paytm) {
//			Paytm pm = (Paytm)p1; // Down-casting
//			System.out.println("Down Casting");
//		}
//		else {
//			System.out.println("Why bro Why");
//		}
		 
		
		
//		p.showBalance();
//		p1.showBalance();
//		pm.showBalance();
		
//		p2.showBalance();
	}
}
