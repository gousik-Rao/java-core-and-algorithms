package com.TeluskoCourse.Multithreads;

public class NewClass {
	public static void main(String[] args) throws InterruptedException {
		Counter c = new Counter();
		
//		Anonymous inner class !!
		Runnable one = new Runnable() {
			@Override
			public void run() {
				for(int idx = 1; idx <= 1000; idx++) {
					c.increment();
				}
				System.out.println(Thread.currentThread().getName());

			}
		};
//		Lambda Expression
		Runnable two = () -> {
			for(int idx = 1; idx <= 1000; idx++) {
				c.increment();
			}
		};
		
		Thread t1 = new Thread(one);
		Thread t2 = new Thread(two);
		
		t1.start();
		t2.start();
//		t1.setPriority(Thread.MAX_PRIORITY);
		t1.join();
		
		System.out.println(c.count);
		
//		System.out.println(two.getPriority());
	}
}

class Counter{
	int count;
	synchronized void increment() {
		count++;
	}
}










