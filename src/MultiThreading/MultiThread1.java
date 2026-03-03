package pack.FullStack.Advanced.MultiThreading;

// Creating a thread by extending the Thread class
public class MultiThread1 extends Thread {
	// Note: We can use start() and run() methods to run a thread.
	// The main difference between them is "start() method will create a new thread
	// Whereas "run() method will not create a new thread"
	@Override
	public void run() {
		for(int i=0; i < 50; i++) {
			System.out.println("Run1");
		}
	}
	public static void main(String[] arg) {
		
//		First method by implementing Thread class
		MultiThread1 obj = new MultiThread1();
		obj.start(); 
		
		for(int i=0; i < 50; i++) {
			System.out.println("Main");
		}
		
//		Using the second method by implementing the runnable interface 
		Mutlithread2 obj1 = new Mutlithread2();
		Thread t = new Thread(obj1);
		t.start(); 
		
		for(int i=0; i < 50; i++) {
			System.out.println("Using Interface");
		}
	}
}

class Mutlithread2 implements Runnable{
	
	@Override
	public void run() {
		for(int i=0; i < 50; i++) {
			System.out.println("Run2");
		}
	}
}