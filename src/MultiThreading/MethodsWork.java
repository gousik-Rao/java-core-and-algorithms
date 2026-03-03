package pack.FullStack.Advanced.MultiThreading;

class JoinYield extends Thread {
	public void run() {
		for(int i=0; i <= 10; i++) {
			System.out.println(Thread.currentThread().getName());
			Thread.yield();
		}
	}
}

public class MethodsWork extends Thread{
	@Override
	public void run() {
		for(int i=0; i < 5; i++) {
			System.out.println("Hello World");
			try {
				Thread.sleep(2000);
			}catch(InterruptedException ie) {
				System.out.println(Thread.currentThread().getState());
			}
		}
	}
	public static void main(String[] jdhhf) throws InterruptedException {
//		MethodsWork obj = new MethodsWork();
//		System.out.println(obj.getState()); // It give new as when we create the object it will be in new state
//		obj.start();
//		System.out.println(obj.getState()); // It gives Runnable as the thread is started

		JoinYield t = new JoinYield(); // Thread one
		JoinYield t1 = new JoinYield(); // Thread two
//		Both threads may interfere, so to avoid this we use join() method
		t.start();
		t1.start();
//		t.join();
//		t1.join();
	}
}







