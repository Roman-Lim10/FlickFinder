package com.flickfinder.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * 
 * TODO: Implement this class
 * 
 */

class PersonTest {
	private Person person;
	
	@BeforeEach
	public void setUp() {
		person = new Person(1, "Fred Astaire", 1899);
	}
	
	/**
	 * Test the person object is created with the correct values.
	 */
	@Test
	public void testPersonCreated() {
		assertEquals(1, person.getId());
		assertEquals("Fred Astaire", person.getName());
		assertEquals(1899, person.getBirth());
	}
	
	/**
	 * Test the movie object is created with the correct values.
	 */
	@Test
	public void testMovieSetters() {
		person.setId(2);
		person.setName("Morgan Freeman");
		person.setBirth(1937);
		assertEquals(2, person.getId());
		assertEquals("Morgan Freeman", person.getName());
		assertEquals(1937, person.getBirth());
	}


}
