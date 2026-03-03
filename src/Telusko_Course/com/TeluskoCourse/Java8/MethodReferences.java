package com.TeluskoCourse.Java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@FunctionalInterface
interface A{
	void run();
}

public class MethodReferences {
	
	A a = () -> {}; // this is even possible
	
	public static void main(String[] args) {
		List<String> names = Arrays.asList("Jaggu", "Mannu", "Raju");

//		List<String> uNames = names.stream()
///* This is method reference */	.map(String::toUpperCase)
//									.toList();
//		
//		uNames.forEach(System.out::println);
		
		List<Student> students = new ArrayList<>();
		
//		Using for loop
//		for(String name : names) {
//			students.add(new Student(name));
//		}
		
//		Using Streams
		students = names.stream()
						.map(Student::new)
						.toList();
		
		System.out.println(students);
	}
}

class Student{
	private int age;
	private String name;

	public Student() {
		super();
	}
	public Student(String name) {
		super();
		this.name = name;
	}
	
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + "]";
	}
	
	
}