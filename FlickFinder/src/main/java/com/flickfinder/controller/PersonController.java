package com.flickfinder.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.flickfinder.dao.PersonDAO;
import com.flickfinder.model.Movie;
import com.flickfinder.model.Person;

import io.javalin.http.Context;

public class PersonController {
	
    private final PersonDAO personDao;

    // Constructor that takes the DAO (NOT a Connection)
    public PersonController(PersonDAO personDao) {
        this.personDao = personDao;
    }

    // This method handles GET /people
    public void getAllPeople(Context ctx) {
        try {
            int limit = ctx.queryParamAsClass("limit", Integer.class).getOrDefault(50);
            if (limit <= 0) limit = 50;
            ctx.json(personDao.getAllpeople(limit));
        } catch (SQLException e) {
            ctx.status(500).result("Database error");
            e.printStackTrace();
        }
    }

    // This method handles GET /people/{id}
    public void getPersonById(Context ctx) {
        try {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Person person = personDao.getPersonById(id);
            if (person == null) {
            	ctx.status(404);
                ctx.result("Person not found");
            } else {
                ctx.json(person);
            }
        } catch (SQLException e) {
            ctx.status(500);
            ctx.result("Database error");
            e.getMessage();
        }
    }
    
    //This method handles GET /movies/{id}
    public void getMoviesStarringPerson(Context ctx) {
        int personId = Integer.parseInt(ctx.pathParam("id"));
        try {
            List<Movie> movies = personDao.getMoviesStarringPerson(personId);
            if (movies.isEmpty()) {
                ctx.status(404).result("No movies found for person ID: " + personId);
            } else {
                ctx.json(movies);
            }
        } catch (SQLException e) {
            ctx.status(500).result("Database error: " + e.getMessage());
        }
    }
    
    public void getMoviesByPersonId(Context ctx) {
        
    }


}


