package com.flickfinder.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.flickfinder.model.Movie;
import com.flickfinder.model.Person;

/**
 * TODO: Implement this class
 * 
 */
public class PersonDAO {
	
	private final Connection connection; 
	
	//constructor to initialise connection
	public PersonDAO(Connection connection) {
		this.connection = connection;
	}
	// for the must have requirements, you will need to implement the following
	// methods:
	// - getAllPeople()
	// - getPersonById(int id)
	// you will add further methods for the more advanced tasks; however, ensure your have completed 
	// the must have requirements before you start these.  

	public List<Person> getAllpeople(int limit) throws SQLException {
	    List<Person> people = new ArrayList<>();
	    String query = "SELECT * FROM people LIMIT ?";
	    try (PreparedStatement ps = connection.prepareStatement(query)) {
	        ps.setInt(1, limit);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            people.add(new Person(rs.getInt("id"), rs.getString("name"), rs.getInt("birth")));
	        }
	    }
	    return people;
	}

	public Person getPersonById(int id) throws SQLException {

		String statement = "select * from people where id = ?";
		PreparedStatement ps = connection.prepareStatement(statement);
		ps.setInt(1, id);
		ResultSet rs = ps.executeQuery();

		if (rs.next()) {

			return new Person(rs.getInt("id"), rs.getString("name"), rs.getInt("birth"));
		}
	
		// return null if the id does not return a person.
		return null;
	}
	
	public List<Movie> getMoviesStarringPerson(int personId) throws SQLException {
	    List<Movie> movies = new ArrayList<>();
	    String query = """
	        SELECT m.id, m.title, m.year
	        FROM movies m
	        JOIN stars s ON m.id = s.movie_id
	        WHERE s.person_id = ?
	    """;
	    try (PreparedStatement ps = connection.prepareStatement(query)) {
	        ps.setInt(1, personId);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            movies.add(new Movie(rs.getInt("id"), rs.getString("title"), rs.getInt("year")));
	        }
	    }
	    return movies;
	}
	
	public List<Person> getAllpeople() throws SQLException {
	    return getAllpeople(50); // default limit
	}


	
}




