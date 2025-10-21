package com.flickfinder.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.flickfinder.model.Movie;
import com.flickfinder.model.Person;
import com.flickfinder.util.Database;
import com.flickfinder.util.Seeder;

/**
 * TODO: Implement this class
 */
class PersonDAOTest {

	/**
	 * The person data access object.
	 */
	private PersonDAO personDAO;

	/**
	 * Seeder
	 */
	private Seeder seeder;

	/**
	 * Sets up the database connection and creates the tables.
	 * This uses an in-memory database for test isolation.
	 */
	@BeforeEach
	void setUp() {
		String url = "jdbc:sqlite::memory:";
		seeder = new Seeder(url);
		Database.getInstance(seeder.getConnection());
		personDAO = new PersonDAO(seeder.getConnection());
	}

	/**
	 * Tests the getAllPeople method.
	 * The seeder inserts 5 people, so we expect that back.
	 */
	@Test
	void testGetAllPeople() {
		try {
			List<Person> people = personDAO.getAllpeople();
			assertEquals(5, people.size());
		} catch (SQLException e) {
			fail("SQLException thrown");
			e.printStackTrace();
		}
	}

	/**
	 * Tests the getPersonById method.
	 * Should return the correct person.
	 */
	@Test
	void testGetPersonById() {
		try {
			Person person = personDAO.getPersonById(1);
			assertNotNull(person);
			assertEquals("Tim Robbins", person.getName());
		} catch (SQLException e) {
			fail("SQLException thrown");
			e.printStackTrace();
		}
	}

	/**
	 * Tests the getPersonById method with a non-existent ID.
	 * Should return null.
	 */
	@Test
	void testGetPersonByIdInvalid() {
		try {
			Person person = personDAO.getPersonById(9999);
			assertNull(person);
		} catch (SQLException e) {
			fail("SQLException thrown");
			e.printStackTrace();
		}
	}
	
	@Test
	void testGetMoviesByPersonId() {
	    try {
	        List<Movie> movies = personDAO.getMoviesStarringPerson(1); // Replace with a valid person ID
	        assertNotNull(movies);
	        assertFalse(movies.isEmpty());
	    } catch (SQLException e) {
	        fail("SQLException thrown: " + e.getMessage());
	    }
	}


	@AfterEach
	void tearDown() {
		seeder.closeConnection();
	}
}
