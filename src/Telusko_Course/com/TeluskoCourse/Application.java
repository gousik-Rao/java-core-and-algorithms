package com.TeluskoCourse;

@SuppressWarnings("unused")
public class Application {
	public static void main(String[] args) {
		Application app = new Application();
		
		app.two();
//		app.three();
	}
	
	void three() {
		Laptop lap = Laptop.DELL;
		lap.setPrice(2500);
		System.out.println(lap.getPrice());
		
		for(Laptop laptop : Laptop.values()) { // Gets all objects of type Laptop
			System.out.println(laptop + ": " + laptop.getPrice());
		}
	}
	
	void two() {
		Status s = Status.RUNNING;
		
		System.out.println(s.getClass().getSuperclass());
		
		switch(s) {
		case RUNNING -> System.out.println("All Good");
		case FAILED -> System.out.println("Try Again");
		case PENDING -> System.out.println("Please Wait");
		default -> System.out.println("Done");
		}
		
//		if(s == Status.RUNNING)
//			System.out.println("All Good");
//		else if(s == Status.FAILED)
//			System.out.println("Try Again");
//		else if(s == Status.PENDING)
//			System.out.println("Please Wait");
//		else
//			System.out.println("Done");
	}
	
	void one(){
		int i = 10;
		Status[] st = Status.values();
		
		Status stt = Status.RUNNING;
		
		System.out.println(stt.ordinal()); // This gives the id number for the enum object
		
		for(Status s : st) {
			System.out.println(s + ": " + s.ordinal());
		}
	}
}
