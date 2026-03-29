package org.aula.testIntegrationWithCucumber.exceptions;

public class CurrentEmailIncorrect extends RuntimeException {
    public CurrentEmailIncorrect(String message) {
        super(message);
    }
}
