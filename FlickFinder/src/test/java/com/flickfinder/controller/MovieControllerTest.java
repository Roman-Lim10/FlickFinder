package com.flickfinder.controller;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.flickfinder.dao.MovieDAO;
import com.flickfinder.model.Movie;

import io.javalin.http.Context;
import io.javalin.validation.Validator;

/**
 * Test for the Movie Controller.
 */

class MovieControllerTest {

	/**
	 *
	 * The context object, later we will mock it.
	 */
	private Context ctx;

	/**
	 * The movie data access object.
	 */
	private MovieDAO movieDAO;

	/**
	 * The movie controller.
	 */

	private MovieController movieController;

	@BeforeEach
	void setUp() {
		// We create a mock of the MovieDAO class.
		movieDAO = mock(MovieDAO.class);
		// We create a mock of the Context class.
		ctx = mock(Context.class);

		// We create an instance of the MovieController class and pass the mock object
		movieController = new MovieController(movieDAO);
	}

	/**
	 * Tests the getAllMovies method.
	 * We expect to get a list of all movies in the database.
	 */

	@Test
	void testGetAllMovies() throws SQLException {
	    // Mock queryParamAsClass behavior
	    Validator<Integer> validator = mock(Validator.class);
	    when(ctx.queryParamAsClass("limit", Integer.class)).thenReturn(validator);
	    when(validator.getOrDefault(50)).thenReturn(50);

	    // Prepare mock movie list
	    List<Movie> movies = List.of(
	        new Movie(1, "The Shawshank Redemption", 1994),
	        new Movie(2, "The Godfather", 1972)
	    );

	    // Mock DAO return
	    when(movieDAO.getAllMovies(50)).thenReturn(movies);

	    // Run controller method
	    movieController.getAllMovies(ctx);

	    // Verify interactions
	    verify(movieDAO).getAllMovies(50);
	    verify(ctx).json(movies);
	}

	/**
	 * Test that the controller returns a 500 status code when a database error
	 * occurs
	 * 
	 * @throws SQLException
	 */
	@Test
	void testThrows500ExceptionWhenGetAllDatabaseError() throws SQLException {
	    // Mock query param validator
	    Validator<Integer> validator = mock(Validator.class);
	    when(ctx.queryParamAsClass("limit", Integer.class)).thenReturn(validator);
	    when(validator.getOrDefault(50)).thenReturn(50);

	    // Mock status/result chaining
	    when(ctx.status(anyInt())).thenReturn(ctx);
	    when(ctx.result(anyString())).thenReturn(ctx);

	    // Simulate SQL error
	    when(movieDAO.getAllMovies(50)).thenThrow(new SQLException());

	    // Run
	    movieController.getAllMovies(ctx);

	    // Verify 500
	    verify(ctx).status(500);
	}

	/**
	 * Tests the getMovieById method.
	 * We expect to get the movie with the specified id.
	 */

	@Test
	void testGetMovieById() {
		when(ctx.pathParam("id")).thenReturn("1");
		movieController.getMovieById(ctx);
		try {
			verify(movieDAO).getMovieById(1);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Test a 500 status code is returned when a database error occurs.
	 * 
	 * @throws SQLException
	 */

	@Test
	void testThrows500ExceptionWhenGetByIdDatabaseError() throws SQLException {
		when(ctx.pathParam("id")).thenReturn("1");
		when(movieDAO.getMovieById(1)).thenThrow(new SQLException());
		movieController.getMovieById(ctx);
		verify(ctx).status(500);
	}

	/**
	 * Test that the controller returns a 404 status code when a movie is not found
	 * or
	 * database error.
	 * 
	 * @throws SQLException
	 */

	@Test
	void testThrows404ExceptionWhenNoMovieFound() throws SQLException {
		when(ctx.pathParam("id")).thenReturn("1");
		when(movieDAO.getMovieById(1)).thenReturn(null);
		movieController.getMovieById(ctx);
		verify(ctx).status(404);
	}

}

