package org.aula.testIntegrationWithCucumber.exceptions;

public class CpfDuplicadoException extends RuntimeException {
    public CpfDuplicadoException(String message) {
        super(message);
    }
}
