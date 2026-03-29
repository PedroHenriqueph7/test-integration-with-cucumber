package org.aula.testIntegrationWithCucumber.exceptions.config;

import org.aula.testIntegrationWithCucumber.exceptions.CpfDuplicadoException;
import org.aula.testIntegrationWithCucumber.exceptions.CurrentEmailIncorrect;
import org.aula.testIntegrationWithCucumber.exceptions.PeopleNotFound;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(CpfDuplicadoException.class)
    public ResponseEntity<TemplatError> handleCpfDuplicadoException(CpfDuplicadoException ex) {

        TemplatError error = new TemplatError(ex.getMessage(), HttpStatus.CONFLICT);
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(PeopleNotFound.class)
    public ResponseEntity<TemplatError> handlePeopleNotFoundException(PeopleNotFound peopleNotFound) {

        TemplatError error = new TemplatError(peopleNotFound.getMessage(), HttpStatus.NOT_FOUND);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(CurrentEmailIncorrect.class)
    public ResponseEntity<TemplatError> handleCurrentEmailIncorrectException(CurrentEmailIncorrect exception) {
        TemplatError error = new TemplatError(exception.getMessage(), HttpStatus.BAD_REQUEST);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

}
