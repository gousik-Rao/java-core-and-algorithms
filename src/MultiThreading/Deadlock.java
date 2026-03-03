package pack.FullStack.Advanced.MultiThreading;

class First{
	synchronized public void one(Second s) {
		System.out.println("Method 1 trying to call method 4 in class Second");
		s.four();
	}
	
	synchronized public void two() {
		System.out.println("This is Method 2");
	}
}

class Second{
	synchronized public void three(First f) {
		System.out.println("Method 3 trying to call method 2 in class First");
		f.two();
	}
	
	synchronized void four() {
		System.out.println("This is Method 4");
	}
}

// Class which call the one() method
class Three extends Thread {
	Second s;
	First f;
	Three(Second s, First f){
		this.s = s;
		this.f = f;
	}
	
	public void run() {
		f.one(s);
	}
}

// Main class
public class Deadlock extends Thread{
	Second s;
	First f;
	Deadlock(Second s, First f){
		this.s = s;
		this.f = f;
	}
	public void run() {
		s.three(f);
	}
	
	public static void main(String[] dhfj) {
		First f = new First();
		Second s = new Second();
		Three t = new Three(s, f);
		Deadlock d = new Deadlock(s, f);
		
		t.start();
		d.start();
	}
}















