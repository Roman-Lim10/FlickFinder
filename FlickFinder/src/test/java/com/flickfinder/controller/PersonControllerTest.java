package com.flickfinder.controller;

import static org.mockito.Mockito.*;

import java.sql.SQLException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.flickfinder.dao.PersonDAO;
import com.flickfinder.model.Person;

import io.javalin.http.Context;
import io.javalin.validation.Validator;

/**
 * TODO: Implement this class
 */
class PersonControllerTest {

    private Context ctx;
    private PersonDAO personDAO;
    private PersonController personController;

    @BeforeEach
    void setUp() {
        personDAO = mock(PersonDAO.class);
        ctx = mock(Context.class);
        personController = new PersonController(personDAO);
    }

    /**
     * Test the getAllPeople controller method calls DAO and sets JSON response.
     */
    @Test
    void testGetAllPeople() throws SQLException {
        Validator<Integer> validator = mock(Validator.class);
        when(ctx.queryParamAsClass("limit", Integer.class)).thenReturn(validator);
        when(validator.getOrDefault(50)).thenReturn(50);

        List<Person> people = List.of(
            new Person(1, "Tim Robbins", 1958),
            new Person(2, "Morgan Freeman", 1937)
        );
        when(personDAO.getAllpeople(50)).thenReturn(people);

        personController.getAllPeople(ctx);

        verify(personDAO).getAllpeople(50);
        verify(ctx).json(people);
    }

    /**
     * Test 500 status code if a database error occurs during getAllPeople.
     */
    @Test
    void testThrows500ExceptionWhenGetAllPeopleFails() throws SQLException {
        Validator<Integer> validator = mock(Validator.class);
        when(ctx.queryParamAsClass("limit", Integer.class)).thenReturn(validator);
        when(validator.getOrDefault(50)).thenReturn(50);

        when(ctx.status(anyInt())).thenReturn(ctx);
        when(ctx.result(anyString())).thenReturn(ctx);

        when(personDAO.getAllpeople(50)).thenThrow(new SQLException());

        personController.getAllPeople(ctx);

        verify(ctx).status(500);
    }

    /**
     * Test the getPersonById controller method with valid ID.
     */
    @Test
    void testGetPersonById() throws SQLException {
        when(ctx.pathParam("id")).thenReturn("1");
        Person person = new Person(1, "Tim Robbins", 1958);
        when(personDAO.getPersonById(1)).thenReturn(person);

        personController.getPersonById(ctx);

        verify(personDAO).getPersonById(1);
        verify(ctx).json(person);
    }

    /**
     * Test 500 status code if a database error occurs during getPersonById.
     */
    @Test
    void testThrows500ExceptionWhenGetByIdFails() throws SQLException {
        when(ctx.pathParam("id")).thenReturn("1");
        when(personDAO.getPersonById(1)).thenThrow(new SQLException());

        personController.getPersonById(ctx);

        verify(ctx).status(500);
        verify(ctx).result("Database error");
    }

    /**
     * Test 404 status when no person is found with the given ID.
     */
    @Test
    void testReturns404IfNoPersonFound() throws SQLException {
        when(ctx.pathParam("id")).thenReturn("1");
        when(personDAO.getPersonById(1)).thenReturn(null);

        personController.getPersonById(ctx);

        verify(ctx).status(404);
    }
}

