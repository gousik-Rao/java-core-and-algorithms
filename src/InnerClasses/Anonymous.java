package pack.FullStack.Advanced.InnerClasses;

public class Anonymous {
	public static void main(String[] args) {
//		Anonymous class which we created only for overriding
//		Here JVM internally creates a class and overrides the add() method, and the 
//		Object will be created for the new class which JVM creates internally like ($one extends Anonymous)
		
		Anony object = new Anony() {
			@Override
			void add() {
				System.out.println("Overriden method");
			}
		};
		object.add();
		Abstract ab = new Abstract() {
			void absMethod(){
				System.out.println("Abstract method after overriding");
			}
			void abs2() {
				System.out.println("Abstract method 2 overriden");
			}
		};
		ab.absMethod();
		ab.abs2();
	}
}

class Anony {
	void add() {
		System.out.println("Normal method not overriden");
	}
}

abstract class Abstract {
	abstract void absMethod();
	abstract void abs2();
}
