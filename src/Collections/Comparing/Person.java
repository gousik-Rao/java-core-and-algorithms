package pack.Collections.Comparing;

public class Person implements Comparable<Person>{
	
	int rollNo;
	float marks;
	
	public Person(int rollNo, float marks) {
		this.rollNo = rollNo;
		this.marks = marks;
	}
	
	@Override
	public int compareTo(Person o) {
		return (int) (this.marks - o.marks);
	}
//	@Override
//	public int compare(Person t, Person o) {
//		return (int) (t.marks - o.marks);
//	}

	@Override
	public String toString() {
		return "[" + marks + ", " + rollNo + "]";
	}
	
}
