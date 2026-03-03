package com.TeluskoCourse;

public enum Laptop { // This is a class
	LENOVO(2000), HP(2200), XPS(), DELL(2190); // These are objects.
	
	private int price;
//	Parameterized constructor
	private Laptop(int price){
		this.price = price;
	}
//	Default Constructor
	private Laptop(){}
	
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
}

enum Status{
	RUNNING, FAILED, SUCCESS, PENDING; // Objects
}