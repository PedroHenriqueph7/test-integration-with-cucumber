package org.aula.testIntegrationWithCucumber.exceptions;

public class PeopleNotFound extends RuntimeException {
    public PeopleNotFound(String message) {
        super(message);
    }
}
