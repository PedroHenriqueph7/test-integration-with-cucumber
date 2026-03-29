package org.aula.testIntegrationWithCucumber.dtos;

public record UpdateEmailRequestDto(String cpf, String emailAtual, String newEmail) {
}
