package com.flickfinder.controller;

import java.sql.SQLException;
import java.util.List;

import com.flickfinder.dao.MovieDAO;
import com.flickfinder.model.Movie;
import com.flickfinder.model.MovieRating;
import com.flickfinder.model.Person;

import io.javalin.http.Context;

/**
 * The controller for the movie endpoints.
 * 
 * The controller acts as an intermediary between the HTTP routes and the DAO.
 * 
 * As you can see each method in the controller class is responsible for
 * handling a specific HTTP request.
 * 
 * Methods a Javalin Context object as a parameter and uses it to send a
 * response back to the client.
 * We also handle business logic in the controller, such as validating input and
 * handling errors.
 *
 * Notice that the methods don't return anything. Instead, they use the Javalin
 * Context object to send a response back to the client.
 */

public class MovieController {

	/**
	 * The movie data access object.
	 */

	private final MovieDAO movieDAO;

	/**
	 * Constructs a MovieController object and initializes the movieDAO.
	 */
	public MovieController(MovieDAO movieDAO) {
		this.movieDAO = movieDAO;
	}

	/**
	 * Returns a list of all movies in the database.
	 * 
	 * @param ctx the Javalin context
	 */
	public void getAllMovies(Context ctx) {
	    try {
	        int limit = ctx.queryParamAsClass("limit", Integer.class).getOrDefault(50);
	        if (limit <= 0) limit = 50;
	        ctx.json(movieDAO.getAllMovies(limit));
	    } catch (SQLException e) {
	        ctx.status(500).result("Database error");
	        e.printStackTrace();
	    }
	}

	/**
	 * Returns the movie with the specified id.
	 * 
	 * @param ctx the Javalin context
	 */
	public void getMovieById(Context ctx) {

		int id = Integer.parseInt(ctx.pathParam("id"));
		try {
			Movie movie = movieDAO.getMovieById(id);
			if (movie == null) {
				ctx.status(404);
				ctx.result("Movie not found");
				return;
			}
			ctx.json(movieDAO.getMovieById(id));
		} catch (SQLException e) {
			ctx.status(500);
			ctx.result("Database error");
			e.printStackTrace();
		}
	}
	
	public void getPeopleByMovieId(Context ctx) {
	    int movieId = Integer.parseInt(ctx.pathParam("id"));
	    try {
	        List<Person> stars = movieDAO.getStarsByMovieId(movieId);
	        if (stars.isEmpty()) {
	            ctx.status(404).result("No stars found for movie ID: " + movieId);
	        } else {
	            ctx.json(stars);
	        }
	    } catch (SQLException e) {
	        ctx.status(500).result("Database error: " + e.getMessage());
	    }
	}
	
	public void getStarsByMovieId(Context ctx) {
		getPeopleByMovieId(ctx);
	}
	
	
	public void getRatingsByYear(Context ctx) {
	    try {
	        int year = Integer.parseInt(ctx.pathParam("year"));
	        int limit = ctx.queryParamAsClass("limit", Integer.class).getOrDefault(50);
	        int minVotes = ctx.queryParamAsClass("votes", Integer.class).getOrDefault(1000);

	        List<MovieRating> ratedMovies = movieDAO.getMoviesByYearWithRatings(year, limit, minVotes);
	        if (ratedMovies.isEmpty()) {
	            ctx.status(404).result("No movies found for year: " + year);
	        } else {
	            ctx.json(ratedMovies);
	        }
	    } catch (NumberFormatException e) {
	        ctx.status(400).result("Invalid year format.");
	    } catch (SQLException e) {
	        ctx.status(500).result("Database error: " + e.getMessage());
	        e.printStackTrace();
	    }
	}



}

