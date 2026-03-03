package pack.Singleton;

public class Singleton {
//	Private constructor
	 private Singleton () {

	 }

	 static Singleton instance;

	 public static Singleton getInstance() {
		 // checks whether 1 object only is created or not
		 if (instance == null) {
			 instance = new Singleton();
		 }

		 return instance;
	 }

	
}
