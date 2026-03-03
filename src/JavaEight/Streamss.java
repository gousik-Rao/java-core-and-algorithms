package pack.FullStack.Advanced.JavaEight;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Streamss {
	transient int age; // What is transient ?
	volatile String name, job; // What is volatile ?
	
	public Streamss(int age, String name, String job) {
		this.age = age;
		this.name = name;
		this.job = job;
	}

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
		list.add(20);
		list.add(45);
		list.add(9);
		list.add(31);
		list.add(73);
		list.add(3);
		list.add(45);
		
		System.out.println(list);
		
		list.stream().filter(a -> a > 10).forEach(e -> System.out.println(e)); // Source and intermediate and terminal operators.
		list.stream().forEach(f -> System.out.println(f)); // Source and terminal operators
		
		long lk = list.stream().count(); // count() returns long type value
		System.out.println("Count: " + lk);
		
		List<Integer> list2 = list.stream().filter(a -> a > 10).map(s -> s+s).collect(Collectors.toList());
		System.out.println(list2);
		
		System.out.println(list.stream().sorted().collect(Collectors.toList())); // To sort the objects in ascending order
		System.out.println(list.stream().sorted().distinct().collect(Collectors.toList())); // distinct() removes the duplicates and sort in ascending order
		System.out.println(list.stream().distinct().sorted((x,y) -> y - x).collect(Collectors.toList())); // Removes and sorts the objects in descending order using the comparator interface
	
	
		ArrayList<Streamss> st = new ArrayList<>();
		st.add(new Streamss(23, "Rohith", "Engineer"));
		st.add(new Streamss(30, "Lincoln", "Doctor"));
		st.add(new Streamss(40, "Cetrick", "CEO"));
		st.add(new Streamss(25, "Maanikam", "President"));
		
		System.out.println(st);
		System.out.println(st.stream().sorted((m, n) -> m.age - n.age).collect(Collectors.toList()));
		
		List<Integer> li = Arrays.asList(55, 66, 89, 23, 20, 16, 56);
		List<Integer> lis = Arrays.asList(515, 661, 819, 231, 210, 161, 516);
		System.out.println(li);

		List<List<Integer>> two = Arrays.asList(li, lis); // It gives both list as separate, to make them as single list we use flatMap() method.
		System.out.println(two);
		
		List<Integer> thr = two.stream().flatMap(t -> t.stream()).collect(Collectors.toList()); // flatMap() is used to get the output as specific Object like Integer or Double etc
		System.out.println(thr); // Merges 2 list into a single list.
		System.out.println(thr.stream().limit(4).collect(Collectors.toList())); // Gives only the specified number of elements.
		System.out.println(thr.stream().limit(5).skip(2).collect(Collectors.toList())); // skip() skips the specified number of elements(We can use both skip & limit together).
		System.out.println(thr.stream().filter(r -> r > 100).count());
		
		System.out.println(thr.stream().findAny().get());
		System.out.println(thr.stream().findFirst().get());
		
		System.out.println(thr.stream().anyMatch(r -> r == 55)); // Gives true if any object matches the condition
		System.out.println(thr.stream().allMatch(r -> r % 2 == 0)); // If all the objects satisfy the condition, then gives true
		System.out.println(thr.stream().noneMatch(r -> r == -1)); // If no object matches the condition, gives true
		
		List<Integer> lst = Arrays.asList(20, 34, 56, 78, 12, 20);
//		Java 9 Methods
		System.out.println(lst.stream().takeWhile(tw -> tw > 19).collect(Collectors.toList()));
//		takeWhile() gives the values until the condition becomes false.
		System.out.println(lst.stream().dropWhile(dw -> dw > 19).collect(Collectors.toList()));
//		Whereas dropWhile() gives the values which are after the condition becomes false.
	}

	@Override
	public String toString() {
		return "[age: " + age + ", name: " + name + ", job: " + job + "]";
	}
}

/*
STREAMS:
Intermediate Operator:
filer(): It is used to filter data based on the condition we give. It takes Predicate type as parameter, as the Predicate has test() method which gives boolean as output.
map(): It takes Function type as parameter, as Function has apply() method which is used by the map() method
flatMap(): Used to flatten our results. Mainly used to get the output as specific Object like Integer or Double etc
sorted(): Used to sort the objects. If we use sorted() without parameter, then sorts in ascending order. We can pass comparator to this method for specifying conditions.
distinct(): It is used to remove duplicates.
limit(): It is used to get the specified amount of objects from the collection.
skip(): It is used to specify how many values to not get or skip. (Eg: skip(3) --> skips first 3 objects).
Java 9 methods:
takeWhile(): It gives the values before the condition becomes false. It takes Predicate parameter
dropWhile(): It gives the values after the condition becomes false. It takes Predicate parameter

Terminal Operator:
forEach(): Consumer method override.
reduce(): BinaryOperator functional interface
max(), min(): To get the max and min values from the collections. Here we pass Comparator to compare the objects. They returns Optional type objects
collect(): It collects the objects and returns as list.
count(): It gives the exact count of the objects. It returns Long objects.
findAny(): Returns any element.
findFirst(): Returns first element.
anyMatch(), allMatch(), noneMatch(): It all overrides test() method in the Predicate interface.
*/
























