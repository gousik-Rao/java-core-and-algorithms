package pack.FullStack.Advanced.JavaEight;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;


@SuppressWarnings({"rawtypes", "unchecked"})
public class OptionalClasses {
	public static void main(String[] args) {

		String str = null;
//		System.out.println(str.equals("Hello"));
		
		Optional op = Optional.of("Hello");
		Optional on = Optional.ofNullable(null); // If we give a null value to ofNullable method it gives empty as output.
		
		System.out.println(op);
		System.out.println(on);
		System.out.println(on.equals(str)); // Comparing null string with Optional.
		
		System.out.println(on.isEmpty());
		System.out.println(op.get()); // It gives the value in the object, if not present then throws NoSuchElementException.
		System.out.println(on.orElse("Hello Everyone")); // orElse() gives the objects in on, if not present then gives the value specified in the ().
		
		System.out.println(on.orElseGet(() -> "Java 8")); // It is same as orElse(), but here we override the Supplier's abstract method.
		
		System.out.println(on.isPresent()); // Used check if any object is present.
		op.ifPresent(a -> System.out.println(a + " World")); // It performs the operation in the () if any object is present. Here we override Consumer's abstract method accept()
	
		Optional<String> lm = Optional.ofNullable("Java Developer");
		System.out.println(lm.get());
		
		ArrayList<String> al = new ArrayList<>();
		al.add("Hi");
		al.add(null);
		
//		System.out.println(al.get(1).equals(al.get(0))); NullPointerException, but we can use optional class
		
		ArrayList<Optional> alist = new ArrayList<>();
		alist.add(Optional.of("HEllO"));
		alist.add(Optional.ofNullable(null));
		
		Optional[] option = new Optional[5];
		option[0] = Optional.of("Hello");
		
		System.out.println(Arrays.toString(option));
	}
}

/*
OPTIONAL CLASS:
Optional class is mainly used to avoid the NullPointerException.
When we use objects via this Optional class, then even if the object is null, NullPointerException will not occurs.
It has 2 static methods to create objects:
	1.of(): It will not takes null values. As it creates objects without null values.
	2.ofNullable(): It will accept null values. As it creates objects with null values, but will not throw a NullPointerException.
We can use Optional class as alternative for Wrapper classes.
*/