package pack.AbstractInter;

public interface NestedInterfaces {
	interface Inner{
		class Inter{
			void vanakam() {
				System.out.println("Hai");
			}
		}
	}
	class Inners{
		void hello() {
			System.out.println("Hello friends I'm inside an interface and now I came to know about this feature");
		}
	}
}
