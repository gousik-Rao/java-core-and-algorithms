package pack.FullStack.Advanced.MultiThreading;

public class Task extends Thread{
	
	public void run() {
		try {
			Thread.sleep(3000);
		}catch(InterruptedException e){
			System.out.println(e);
		}
		System.out.println(Thread.currentThread().getName());

	}
	
	public static void main(String[] hdghs) {
		
		for(int i = 1; i <= 100; i++) {
			Task t = new Task();
			t.start();
			try {
				Thread.sleep(1000);
			}catch(InterruptedException er) {
				System.out.println(er);
			}
		}
	}
}
