package org.aula.testIntegrationWithCucumber.repositories;

import org.aula.testIntegrationWithCucumber.entities.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {

    Boolean existsByCpf(String cpf);
    Optional<Paciente> findByCpf(String cpf);
}
