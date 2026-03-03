package com.TeluskoCourse;

@Deprecated @SuppressWarnings("unused")
public class Annotationss {
	public static void main(String[] args) {
		Annotationss an = new Annotationss();
		Two one = new Two();
		
		one.showData();
	}
	
	
}

class One{
	void showData() {
		System.out.println("Class One");
	}
}

class Two extends One{
	@Override
	void showData() {
		System.out.println("Class Two");
	}
}