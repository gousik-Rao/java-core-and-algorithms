package pack.FullStack.BasicAdvance.MultiThreading;

public class RunnableThread implements Runnable{

	public void run() {
		for(int i = 1; i <= 10; i++) {
			System.out.println("Paris");
		}
	}
	
	public static void main(String[] iir) {
		RunnableThread rt = new RunnableThread(); // Thread one
		One one = new One(); // Thread two
		Two two = new Two(); // Thread three
		
		Thread t = new Thread(rt);
		Thread t1 = new Thread(one);
		Thread t2 = new Thread(two);
		
		try {
			t.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		t.start();
//		t.suspend();
//		t.resume();
		System.out.println(t.isAlive());
		
		t2.start();
		t1.start();
	}
}

class One implements Runnable {
	public void run() {
		for(int i = 1; i <= 20; i++) {
			System.out.println("Olympics");
		}
	}
}


class Two implements Runnable {
	public void run() {
		for(int i = 1; i <= 20; i++) {
			System.out.println("2024");
		}
	}
}