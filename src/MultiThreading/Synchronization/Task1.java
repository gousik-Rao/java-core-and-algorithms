package pack.FullStack.Advanced.MultiThreading.Synchronization;

public class Task1 extends Thread{
	
	Task1 t;
	boolean evenOdd;
	
	Task1 (Task1 t, boolean evOd){
		this.t = t;
		this.evenOdd = evOd;
	}
	Task1(){
		
	}
	
//	run method overriding from the Thread class
	public void run() {
		if(evenOdd) {
			t.oddNumbers();
		}else {
			t.evenNumbers();
		}
	}
	
//	To print odd numbers from 1 to 100
	synchronized public void oddNumbers() {
		for(int i = 0; i < 101; i += 2) {
			System.out.println(i + " ");
			notify();

			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}
	
//	To print even numbers from 1 to 100
	synchronized public void evenNumbers() {
		
		for(int i = 1; i < 101; i += 2) {
			System.out.println(i + " ");
			notify();
			
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
//	main thread
	public static void main(String[] dh0f) {
		Task1 t = new Task1();

		Task1 t2 = new Task1(t, false); // Prints even numbers
		Task1 t1 = new Task1(t, true); // Prints odd numbers
		
		t1.start();
		t2.start();
		
	}
}
