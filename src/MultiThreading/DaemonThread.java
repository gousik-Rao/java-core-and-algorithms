package pack.FullStack.Advanced.MultiThreading;

public class DaemonThread extends Thread{
	
	public void run() {
		for(int i = 1; i <= 10; i++) {
			System.out.println("Hello " + i);
		}
	}
	
	public static void main(String[] kkff) {
		DaemonThread dm = new DaemonThread();
//		Setting a thread as daemon thread
		dm.setDaemon(true);
//		This thread runs until the main thread stops its execution
		dm.start();
		
		System.out.println(dm.isDaemon()); // Checks if the thread is daemon
		System.out.println(dm.isAlive()); // Checks if the thread is in execution or not
		System.out.println("Vanakam da Mapla");
	}
}
