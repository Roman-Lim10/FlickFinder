package com.flickfinder.model;

/**
 * A person in the movie database.
 * 
 * @TODO: Implement this class
 */
public class Person {

	// - Add your code here: use the MovieDAO.java as an example
	// - Check the ERD and database schema in the docs folder
	// (./docs/database_schema.md) to ensure each column in the People table
	// has an attribute in the model. (DELETE THIS COMMENT WHEN DONE)
    private int id;
    private String name;
    private int birth;

    
    public Person(int id, String name, int birth) {
        this.id = id;
        this.name = name;
        this.birth = birth;
    }
    
    
	/**
	 * Returns the unique identifier of the movie.
	 *
	 * @return the id of the movie
	 */
	public int getId() {
		return id;
	}

	/**
	 * Sets the unique identifier of the movie.
	 *
	 * @param id the id to set
	 */
	public void setId(int id) {
		this.id = id;
	}

	/**
	 * Returns the title of the movie.
	 *
	 * @return the title of the movie
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the title of the movie.
	 *
	 * @param title the title to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * Returns the release year of the movie.
	 *
	 * @return the release year of the movie
	 */
	public int getBirth() {
		return birth;
	}

	/**
	 * Sets the release year of the movie.
	 *
	 * @param year the release year to set
	 */
	public void setBirth(int birth) {
		this.birth = birth;
	}

	/**
	 * Returns a string representation of the Movie object.
	 * This is primarily used for debugging purposes.
	 *
	 * @return a string representation of the Movie object
	 */
	@Override
	public String toString() {
		return "Movie [id=" + id + ", Name=" + name + ", birth=" + birth + "]";
	}

}

