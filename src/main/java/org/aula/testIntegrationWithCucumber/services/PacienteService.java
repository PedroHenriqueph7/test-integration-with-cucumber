package org.aula.testIntegrationWithCucumber.services;

import org.aula.testIntegrationWithCucumber.dtos.UpdateEmailRequestDto;
import org.aula.testIntegrationWithCucumber.entities.Paciente;
import org.aula.testIntegrationWithCucumber.exceptions.CpfDuplicadoException;
import org.aula.testIntegrationWithCucumber.exceptions.CurrentEmailIncorrect;
import org.aula.testIntegrationWithCucumber.exceptions.PeopleNotFound;
import org.aula.testIntegrationWithCucumber.repositories.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PacienteService {


    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) { this.pacienteRepository = pacienteRepository;}

    @Transactional
    public Paciente save(Paciente paciente) {

        boolean exitsPaciente = pacienteRepository.existsByCpf(paciente.getCpf());

        if (exitsPaciente) { throw new CpfDuplicadoException("CPF já cadastrado"); }

        pacienteRepository.save(paciente);
        return paciente;
    }

    @Transactional(readOnly = true)
    public Paciente findById(Long id) {

        Paciente pacienteSalvo = pacienteRepository.findById(id).orElseThrow(()-> new PeopleNotFound("Pessoa não encontrada!!"));

        return pacienteSalvo;
    }

    @Transactional
    public void updateEmail(UpdateEmailRequestDto dto) {

        Paciente paciente = pacienteRepository.findByCpf(dto.cpf()).orElseThrow(()-> new PeopleNotFound("Paciente não encontrado apartir do Cpf informado!!"));

        if (!dto.emailAtual().equals(paciente.getEmail())) { throw new CurrentEmailIncorrect("Email informado como atual não esta correto");}

        paciente.setEmail(dto.newEmail());

        pacienteRepository.save(paciente);
    }
}
