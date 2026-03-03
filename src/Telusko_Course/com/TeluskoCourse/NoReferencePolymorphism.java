package com.TeluskoCourse;

public class NoReferencePolymorphism {
	public static void main(String[] args) {
		new ClassTwo().display();
	}
}

class ClassOne{
	void display() {
		System.out.println("Class One !");
	}
}

class ClassTwo extends ClassOne{
	void display() {
		new ClassOne().display();
		System.out.println("Class Two !");
	}
}