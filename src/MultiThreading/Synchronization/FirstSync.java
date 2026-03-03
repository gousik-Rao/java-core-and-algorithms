package pack.FullStack.Advanced.MultiThreading.Synchronization;

public class FirstSync extends Thread{

	Second obj;
	String name;
	
	FirstSync (Second obj, String name){
		this.name = name;
		this.obj = obj;
	}
	@Override
	public void run() {
		obj.say(name);
	}
	
	public synchronized void m1() {}
	public synchronized void m2() {}
	public synchronized void m3() {}
	public synchronized void m4() {}
	
//	Main thread
	static public void main() throws InterruptedException{
		Second t = new Second();
		FirstSync fs = new FirstSync(t,"Gousik");
		FirstSync f1 = new FirstSync(t, "Everyone");

		fs.start(); // Thread 1
		f1.start(); // Thread 2
	}
}

class Second {
//	Used for thread synchronization
	synchronized void say(String name) {
		Thread.yield();
		for(int i = 0; i < 5; i++) {
			System.out.print("Hello...");
//			try {
//				Thread.sleep(2000);
//			} catch (InterruptedException ie) {
//				System.out.println(ie.hashCode());
//			}
			System.out.println(name + " ");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException ie) {
				System.out.println(ie);
			}
		}
	}
}