package pack.FullStack.Advanced.InnerClasses;

interface InterAn{
	void sample();
}

public class Anonymous1 {
	public static void main(String[] pqrs) {
		InterAn ia = new InterAn() { // creates a class internally for example
			public void sample() {	 // class $Third implements Anonymous1
				System.out.println("Interface anonymous method " + Thread.currentThread().getName());
			}
		};
		ia.sample();
		
		Runnable rn = new Runnable() { // JVM internally creates a class ($One implements Runnable) inbuilt
			public void run() {
//				try {
//					Thread.sleep(3000);
//				}catch(InterruptedException _) {
//				}
				System.out.println("Run method overriden in Anonymous class " + Thread.currentThread().getName());
			}
		};
		Thread th = new Thread(rn);
		
		th.start();
		
		Thread th1 = new Thread() {
			public void run() {
				System.out.println(Thread.currentThread().getName());
				System.out.println("Run method overriden in Thread class!");
			}
		};
		th1.start();
	}
}

