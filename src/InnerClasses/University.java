package pack.FullStack.Advanced.InnerClasses;

@SuppressWarnings("unused")
public class University {
//	Private inner classes
	private class Student {
		private String name, department;
		private int id;
	}
	private class Professor {
		private String name, department;
		private int id;
	}
	public static void main(String[] pqrs) {
		University un = new University();
		Student st = un.new Student();
		un.setID(st, 101);
		un.setDept(st, "Computer Science");
		un.setName(st, "RDJ");
		System.out.println("ID: " + un.getID(st) + "\nName: " + un.getName(st) + "\nDepartment: " + un.getDepartment(st));
	}
//	Getters
	public int getID(Student st) {
		return st.id;
	}
	public String getName(Student st) {
		return st.name;
	}
	public String getDepartment(Student st) {
		return st.department;
	}
//	Setters
	public void setID(Student st, int id) {
		st.id = id;
	}
	public void setName(Student st, String name) {
		st.name = name;
	}
	public void setDept(Student st, String department) {
		st.department = department;
	}
}
