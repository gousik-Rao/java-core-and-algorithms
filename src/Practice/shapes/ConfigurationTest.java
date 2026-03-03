package pack.Practice.shapes;

import static org.junit.jupiter.api.Assertions.*;

//import java.io.ByteArrayOutputStream;
//import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ConfigurationTest {
	Configuration instance;
//	private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
//	private final PrintStream print = System.out;
	@BeforeEach
	public void setUp() {
		instance = Configuration.getInstance("Hibernate");
		
	}
	
	@AfterEach
	public void tearDown() {
		
	}

	@Test
	public void getInstanceTest() {
//		Configuration.getInstance("Hibernate");
		assertEquals("Hibernate",instance);
	}
	
	@Test
	public void setModeTest() {
		instance.setMode("Under Maintenance");
//		assertEquals("Under Maintenance")
	}

	@Test
	public void getModeTest() {
		assertEquals("Hibernate",instance.getMode());
	}
}
