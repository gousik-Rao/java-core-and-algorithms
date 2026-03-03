package pack.FullStack.BasicAdvance.MultiThreading;

class Doubles { 
	int count = 0; 
	public synchronized void increment() {
		count++;
	}
}

class Concept implements Runnable{
	Doubles one;
//	Copy constructor
	Concept(Doubles one){
		this.one = one;
	}
	
	@Override
	public void run() {	
		for(int i = 1 ; i <= 500; i++) {
			one.increment();
		}
	}
}

public class Synchronization {
	public static void main(String[] okfr) {
		Doubles dob = new Doubles();
		Concept conn = new Concept(dob);
		
		Thread th1 = new Thread(conn); // Aggregation
		Thread th2 = new Thread(conn); // Aggregation
		
		th1.start();
		th2.start();
		
//		Join operation is used to prevent 2 threads to not interfere and run separately
//		But when both the threads access the same then we may encounter unwanted behavior to avoid this we use synchronized
		try {
			th1.join();
			th2.join();
		}catch(InterruptedException ie) {
			ie.getStackTrace();
		}
		
		System.out.println(dob.count);
	}
}
