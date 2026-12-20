package ie.tud;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SimpleMathTest {

	@Test
	void testAdd() {
		int result = SimpleMath.add(3, 4);
		assertEquals(7, result);
	}

	@Test
	void testSubtract() {
		int result = SimpleMath.subtract(7, 5);
		assertEquals(2, result);
	}

}
