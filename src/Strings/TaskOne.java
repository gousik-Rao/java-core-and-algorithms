package pack.FullStack.Advanced.Strings;

import java.util.*;

class Four {

	int a, b;
}

class Two {
	Scanner s = new Scanner (System.in);	
	void method1(Four o) {
		System.out.println("Enter the first num");
		o.a = s.nextInt();
		System.out.println("Enter the second num");
		o.b = s.nextInt();
	}
	
}

class Three {
	int method2(Four o) {
		return o.a + o.b;
	}
}

public class TaskOne{
	public static void main(String[] arg) {
		Four o = new Four();
		Two tw = new Two();
		Three t = new Three();
		
		tw.method1(o);
		System.out.println(t.method2(o));

	}
}

