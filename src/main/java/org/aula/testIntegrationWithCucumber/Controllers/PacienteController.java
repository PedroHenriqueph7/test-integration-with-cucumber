package org.aula.testIntegrationWithCucumber.Controllers;

import org.aula.testIntegrationWithCucumber.dtos.UpdateEmailRequestDto;
import org.aula.testIntegrationWithCucumber.entities.Paciente;
import org.aula.testIntegrationWithCucumber.services.PacienteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping( value = "/pacientes" )
public class PacienteController {

    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @PostMapping
    public ResponseEntity<Paciente> save(@RequestBody Paciente paciente) {
        Paciente pacienteSalvo = pacienteService.save(paciente);

        return ResponseEntity.status(HttpStatus.CREATED).body(pacienteSalvo);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Paciente> findById(@PathVariable Long id) {

        Paciente paciente = pacienteService.findById(id);
        return ResponseEntity.ok(paciente);
    }

    @PatchMapping(value = "/update-email")
    public ResponseEntity<String> updateEmail(@RequestBody UpdateEmailRequestDto dto) {

        pacienteService.updateEmail(dto);

        return ResponseEntity.ok("Email atualizado com sucesso");
    }

}
