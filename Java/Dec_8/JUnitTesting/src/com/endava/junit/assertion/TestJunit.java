package com.endava.junit.assertion;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestJunit {
	
	@Test
	public void exampleTest() {
		int result = someMethod();
		Assertions.assertEquals(43, result, "The result should be 42");
	}

	private int someMethod() {
		return 42;
	}

}
