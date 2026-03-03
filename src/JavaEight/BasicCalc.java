package pack.FullStack.Advanced.JavaEight;

import java.util.Scanner;

@SuppressWarnings("resource")
public class BasicCalc {
	
	public static void main(String[] args) {
		Operation add = (a, b) -> a + b;
		Operation sub = (a, b) -> a - b;
		Operation mul = (a, b) -> a * b;
		Operation div = (a, b) -> b == 0 ? 0.0 : a / b;
		Scanner s = new Scanner(System.in);
		BasicCalc bc = new BasicCalc();
		while(true) {
			System.out.print("Enter Operation (+, -, *, /): ");
			String operator = s.nextLine();
			int num1 = s.nextInt(), num2 = s.nextInt();
			s.nextLine();
			switch(operator) {
			case "+" -> { System.out.println(bc.operate(num1, num2, add)); }
			case "-" -> { System.out.println(bc.operate(num1, num2, sub)); }
			case "*" -> { System.out.println(bc.operate(num1, num2, mul)); }
			case "/" -> { System.out.println(bc.operate(num1, num2, div)); }
			default -> {
				System.out.println("Operation not supports");
				throw new RuntimeException("Operation not supports");
				}
			}
		}
	}
	double operate(int a, int b, Operation op) {
		return op.operation(a, b);
	}
}

@FunctionalInterface
interface Operation{
	Double operation(double a, double b);
}

/*

Set 1:
1.Implement a calculator application that performs basic arithmetic operations 
(addition, subtraction, multiplication, division) using lambda 
expressions and a user-defined functional interface for each operation.
2.Write a program to filter a list of strings based on a given condition using the 
 functional interface. For example, filter out all strings that start with 
the letter "A".
3.Develop a program to calculate the factorial of a given number using a lambda 
expression and the UnaryOperator functional interface.
4.Create a program to sort a list of strings by their lengths using a lambda 
expression and the Comparator functional interface.

Set 2:
1.Write a program to print the product of corresponding elements 
from two lists of integers using the BiConsumer functional 
interface.
2.Write a program to combine two lists of integers by adding 
corresponding elements together using the BiFunction functional 
interface and a loop.
3.Write a program to print each element of a list using the Consumer 
functional interface.
4.Write a program to filter even numbers from a list of integers 
using the Predicate functional interface
*/