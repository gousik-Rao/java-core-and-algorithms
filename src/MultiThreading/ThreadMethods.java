package pack.FullStack.Advanced.MultiThreading;

public class ThreadMethods extends Thread{
	
	public void run() {
		System.out.println("Method 1");
		Thread.currentThread().setName("Car"); // Changes the main thread name 

		System.out.println(Thread.currentThread().getName());

	}
	
	public static void main(String[] arfgg) {
		
		ThreadMethods obj = new ThreadMethods();
		obj.start();
		
		RunInt ob = new RunInt();
		Thread t = new Thread(ob);
		t.start();
		
		obj.setName("Doll"); // Here the thread obj runs first so it prints name as car, and when it reaches here it assigns the name as "Doll"
		t.setName("Tree");
		Thread.currentThread().setName("Main Class Method"); // Changes the main thread name 
		
		System.out.println(obj.getName());
		System.out.println(t.getName());
		
		System.out.println(Thread.currentThread().getName()); // This method is used to get the name of the current thread running
		
//		Setting Priorities
		obj.setPriority(9);
		t.setPriority(7);
		Thread.currentThread().setPriority(4);
		
//		Printing the priorities
		System.out.println(obj.getPriority());
		System.out.println(t.getPriority());
		System.out.println(Thread.currentThread().getPriority());
	}
}

class RunInt implements Runnable{
	public void run() {
		System.out.println("Method 2");
		System.out.println(Thread.currentThread().getName());

	}
}








