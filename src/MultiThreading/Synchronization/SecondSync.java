package pack.FullStack.Advanced.MultiThreading.Synchronization;

public class SecondSync extends Thread{
	
//	Inter thread communication
	Stationary ss;
//	Constructor
	SecondSync(Stationary ss){
		this.ss = ss;
	}
	
	public void run() {
		ss.load(100);
	}
	public static void main(String[] yhrhe) {
//		Stationary class which has the method definition
		Stationary st = new Stationary();
		
		Backup bp = new Backup(st);
		bp.start();

		SecondSync sc = new SecondSync(st);
		sc.start();
	}
}

// Backup class having another run() method
class Backup extends Thread{
	Stationary ss;
	
	Backup(Stationary ss){
		this.ss = ss;
	}
	
	public void run() {
		ss.buyNoteBook(50);
	}
}

class Stationary {
	int noteBooks = 20;
	
	synchronized void buyNoteBook(int noteBooksNeeded) {
		if(noteBooks < noteBooksNeeded) {
			System.out.println("Waiting....");
			try {
				Thread.sleep(3000);
			}catch(InterruptedException ie) {
				System.out.println(ie);
			}
			
			try {
				wait();
			}catch(InterruptedException ie) {
				
			}
			noteBooks -= noteBooksNeeded;
			System.out.println("After small delay order completed successfully");
			System.out.printf("Notebook Stocks remaining: %d%n%n", noteBooks);
			
		}else {
			noteBooks -= noteBooksNeeded;
			System.out.println("Order completed successfully");
			System.out.printf("Notebook Stocks remaining: %d%n%n", noteBooks);
		}
	}
	
	synchronized void load(int noteBooksToLoad) {
		noteBooks += noteBooksToLoad;
		System.out.println("Stocks added successfully");
		System.out.printf("Notebook Stocks remaining: %d%n%n", noteBooks);
		try {
			Thread.sleep(3000);
		}catch(InterruptedException ie) {
			System.out.println(ie);
		}
		notify();
	}
}

