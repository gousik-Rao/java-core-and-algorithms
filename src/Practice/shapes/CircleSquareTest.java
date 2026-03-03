package pack.Practice.shapes;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CircleSquareTest {
	private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
	private final PrintStream print = System.out;
	
	
	
	@BeforeEach
	public void setUp() {
		System.setOut(new PrintStream(outputStreamCaptor));
	}
	
	@AfterEach
	public void instance() {
		System.setOut(print);
		outputStreamCaptor.reset();
	}

	@Test
	public void circleAreaTest() {
		Circle.area(5);
		String expOpt = "Circle\n   Area : 78.5";
		assertEquals(expOpt, outputStreamCaptor.toString().trim());
	}
	
	@Test
	public void squareAreaTest() {
		Square.area(5);
		String expopt = "25.0";
		assertEquals(expopt, outputStreamCaptor.toString().trim());

	}

}
