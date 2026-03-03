package pack.Collections.Generics;

import java.io.Serializable;

public class Printer<V, T extends Serializable & Comparable<T>> { // T - type parameter, It is bounded generic
	private T thingToPrint;
	private V thingToDo;
	
	Printer(T thingToPrint){
		this.thingToPrint = thingToPrint;
	}
	
	Printer(V thingToDo){
		this.thingToDo = thingToDo;
	}
	
	Printer (V firstThing, T secondThing){
		this.thingToDo = firstThing;
		this.thingToPrint = secondThing;
	}
	
	public void operation() {
		System.out.println(thingToDo);
	}
	public void print() {
		System.out.println(thingToPrint);
	}
}
