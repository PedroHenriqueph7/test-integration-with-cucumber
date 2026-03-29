package org.aula.testIntegrationWithCucumber.exceptions.config;

import org.springframework.http.HttpStatus;

public class TemplatError {
    private String message;
    private HttpStatus status;

    public TemplatError(String message, HttpStatus status) {
        this.message = message;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
