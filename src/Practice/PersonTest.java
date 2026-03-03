package pack.Practice;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@SuppressWarnings("unused")
class PersonTest {
	private Person person;
	
	@BeforeEach
	public void setUp() {
		person = new Person();
	}
	
	@Test
	public void getPrintDetails() {
		 person.printDetails();
	}
	
	

}
