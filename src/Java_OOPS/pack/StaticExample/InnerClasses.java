package pack.StaticExample;

@SuppressWarnings("preview")
public class InnerClasses {
//	Static inner class
	static class Test {
		String name;
	    public Test(String name) {
	        this.name = name;
	    }
	    @Override
	    public String toString() {
	        return "Vanakam";
	    }
	}
	void main(String args) {
		
	}
	public static void main(String[] args) {
		Test a = new Test("Kunal");
	    Test b = new Test("Rahul");
	    System.out.print(a+"\n");
	    System.out.println(a.name);
	    System.out.printf(STR."\{b.name}\n"); // String template
	    
		
//		Anonymous class
		InnerClasses ic = new InnerClasses() { // Here jvm creates a internal class $one and extends it from the InnerClasses
			@Override
			public void main(String args) {
				System.out.println("Anonymous class");
			}
		};
		ic.main("Hello");
		ic.method();
		
		Normal nl = ic.new Normal();
		nl.inner();
		String[] op = {"", ""};
		Normal.main(op);
	}
	
//	Method local inner class
	public void method() {
		class Inner{
			void innerMethod() {
				System.out.println("Hello World");
			}
		}
		Inner ir = new Inner();
		ir.innerMethod();
	}
	
//	Normal Inner class
	class Normal {
		void inner() {
			System.out.println("Normal Inner class");
		}
		public static void main(String[] pqrs) {
			InnerClasses t = new InnerClasses();
			Normal n = t.new Normal();
			n.inner();
		}
	}
}

