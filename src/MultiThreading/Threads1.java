package pack.FullStack.BasicAdvance.MultiThreading;

@SuppressWarnings("deprecation")
public class Threads1 extends Thread{
	@Override
	public void run() {
		System.out.println("Start");
		
//		t2.two();
//		try {
//			Thread.sleep(5000);
//		}catch(InterruptedException ie) {
//			ie.getMessage();
//		}
//		t3.three();
	}
	
	public static void main(String[] okkf) {
		Threads2 t2 = new Threads2();
		Threads3 t3 = new Threads3();
		
		System.out.println("State: " + t2.getState());
		t2.start();
		t3.start();
		
		System.out.println("Thread name: " + currentThread().getName() + " ID: " + Thread.currentThread().getId());
//		t2.setName("Thread 1");
//		t3.setName("Thread 2");
		System.out.println("State: " + t2.getState());
		try {
			Thread.sleep(4900);
		}catch(InterruptedException ie) {
			ie.getMessage();
		}
		System.out.println("State: " + t2.getState());
	}
}

@SuppressWarnings("deprecation")
class Threads2 extends Thread{ 
	public void run() {
		for(int i = 0; i < 5; i++) {
			System.out.println("Hello World!");
			try {
				Thread.sleep(500);
			}catch(InterruptedException ie) {
				ie.getMessage();
			}
		}
		System.out.println(Thread.currentThread().getName() + " " + Thread.currentThread().getId());
	}
}

@SuppressWarnings("deprecation")
class Threads3 extends Thread{ 
	public void run() {
		try {
			Thread.sleep(5000);
		}catch(InterruptedException ie) {
			ie.getMessage();
		}
		for(int i = 0; i < 5; i++) {
			System.out.println("Java Development");
			try {
				Thread.sleep(500);
			}catch(InterruptedException ie) {
				ie.getMessage();
			}
		}
		System.out.println(Thread.currentThread().getName() + " " + Thread.currentThread().getId());	
	}
}