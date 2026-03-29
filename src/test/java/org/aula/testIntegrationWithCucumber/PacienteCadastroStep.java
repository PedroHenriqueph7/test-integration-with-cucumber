package org.aula.testIntegrationWithCucumber;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.pt.*;
import org.aula.testIntegrationWithCucumber.entities.Paciente;
import org.aula.testIntegrationWithCucumber.repositories.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class PacienteCadastroStep {

    @Autowired
    private TestRestTemplate testRestTemplate;

    @Autowired
    private PacienteRepository pacienteRepository;

    private Paciente pacienteRequest;
    private ResponseEntity<Paciente> response;
    private ResponseEntity<Object> responseError;

    // cadastro bem sucedido

    @Dado("que eu possuo os seguintes dados do paciente:")
    public void queEuPossuoOsSeguintesDadosDoPaciente(DataTable dataTable) {
        Map<String, String> dadosPaciente = dataTable.asMaps().get(0);

        pacienteRequest = new Paciente();
        pacienteRequest.setNome(dadosPaciente.get("nome"));
        pacienteRequest.setEmail(dadosPaciente.get("email"));
        pacienteRequest.setCpf(dadosPaciente.get("cpf"));

    }

    @Quando("eu faço uma requisição POST para cadastrar o paciente")
    public void queEuEnvioUmaRequisicaoPOSTParaCadastrarOPaciente() throws URISyntaxException {

        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        HttpEntity<Paciente> request = new HttpEntity<>(pacienteRequest, headers);
        response = testRestTemplate.exchange(
                new URI("/pacientes"),
                HttpMethod.POST,
                request,
                Paciente.class
        );
    }

    @Então("a resposta deve ter o status code {int}")
    public void aRespostaDeveTerOStatusCode(int statusCode) {
        assertThat(response.getStatusCode().value()).isEqualTo(statusCode);
    }

    @E("a resposta deve conter o nome {string}")
    public void aRespostaDeveConterONomeEsperado(String nomeEsperado) {
        assertThat(response.getBody().getNome()).isEqualTo(nomeEsperado);
    }

     @E("o paciente deve estar salvo no banco de dados")
    public void oPacienteDeveSerSalvoNoBancoDeDados() {
         Long pacienteId = response.getBody().getId();
         Paciente pacienteSalvo = pacienteRepository.findById(pacienteId).orElse(null);

         assertThat(pacienteSalvo).isNotNull();
         assertThat(pacienteSalvo.getNome()).isEqualTo(pacienteRequest.getNome());
         assertThat(pacienteSalvo.getEmail()).isEqualTo(pacienteRequest.getEmail());
         assertThat(pacienteSalvo.getCpf()).isEqualTo(pacienteRequest.getCpf());
     }

     // Caso de erro: Cenário de usuario com CPF já cadastrado no App

    @Dado("que já existe um paciente cadastrado com o CPF {string}")
    public void queJaExisteUmPacienteCadastradoComOCPF(String cpf) {

        pacienteRepository.deleteAll();

        Paciente pacienteExistente = new Paciente();
        pacienteExistente.setNome("Paciente Existente");
        pacienteExistente.setCpf(cpf);
        pacienteExistente.setEmail("pacienteexistente@gmail.com");

        pacienteRepository.save(pacienteExistente);
    }

    @Quando("eu tento cadastrar um novo paciente com o CPF {string}")
    public void euTentoCadastrarUmNovoPacienteComOCPF(String cpf) throws URISyntaxException {

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.set("Content-Type", "application/json");

        Paciente pacienteDuplicado = new Paciente();
        pacienteDuplicado.setNome("Paciente Duplicado");
        pacienteDuplicado.setCpf(cpf);
        pacienteDuplicado.setEmail("pacienteDuplicado@gmail.com");

        HttpEntity<Paciente> request = new HttpEntity<>(pacienteDuplicado, httpHeaders);

        responseError = testRestTemplate.exchange(
                new URI("/pacientes"),
                HttpMethod.POST,
                request,
                Object.class
        );
    }

    @Então("a resposta deve ter o status code de {int}")
    public void aRespostaDeveTerOStatusCodeDe(int statusCode) {
        assertThat(responseError.getStatusCode().value()).isEqualTo(statusCode);
    }

     @E("o corpo da resposta deve conter a mensagem {string}")
    public void oCorpoDaRespostaDeveConterAMensagem(String mensagemEsperada) {
         Map<String, Object> body = (Map<String, Object>) responseError.getBody();
         assertThat(body.get("message").toString()).contains(mensagemEsperada);
     }

}
