package org.aula.testIntegrationWithCucumber;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.aula.testIntegrationWithCucumber.dtos.UpdateEmailRequestDto;
import org.aula.testIntegrationWithCucumber.entities.Paciente;
import org.aula.testIntegrationWithCucumber.repositories.PacienteRepository;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class UpdateEmailPaciente {

    private final PacienteRepository pacienteRepository;
    private TestRestTemplate testRestTemplate;

    private Paciente pacienteSalvo;
    private UpdateEmailRequestDto requestDto;
    private ResponseEntity<String> response;

    public UpdateEmailPaciente(PacienteRepository pacienteRepository, TestRestTemplate testRestTemplate) {
        this.pacienteRepository = pacienteRepository;
        this.testRestTemplate = testRestTemplate;
    }

    @Dado("que ja existe um paciente com esse email cadastrado no sistema:")
    public void queJaExisteUmPacienteComEsseEmailCadastradoNoSistema(DataTable dataTable) {

        List<Map<String, String>> linhas = dataTable.asMaps(String.class, String.class);
        Map<String, String> dadosPaciente = linhas.get(0);

        pacienteSalvo = new Paciente();
        pacienteSalvo.setNome(dadosPaciente.get("nome"));
        pacienteSalvo.setEmail(dadosPaciente.get("email"));
        pacienteSalvo.setCpf(dadosPaciente.get("cpf"));


        pacienteRepository.save(pacienteSalvo);

    }

    @Quando("o funcionario realiza uma solicitacao PATCH para atualizacao do email")
    public void oFuncionarioRealizaUmaSolicitacaoPATCHParaAtualizacaoDoEmail() throws URISyntaxException {

        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        requestDto = new UpdateEmailRequestDto(pacienteSalvo.getCpf(), pacienteSalvo.getEmail(), "pedro.henriqueph@gmail.com");

        HttpEntity<UpdateEmailRequestDto> request = new HttpEntity<>(requestDto, headers);

        response = testRestTemplate.exchange(
                new URI("/pacientes/update-email"),
                HttpMethod.PATCH,
                request,
                String.class
        );

    }

    @Entao("a resposta deve conter o status code {int}")
    public void aRespostaDeveConterOStatusCode(int statusCode) {
        assertThat(response.getStatusCode().value()).isEqualTo(statusCode);
    }

    @E("o retorno da requisicao deve conter a mensagem esperada {string}")
    public void oRetornoDaRequisicaoDeveConterAMensagemEsperada(String mensagemEsperada) {
        assertThat(response.getBody()).isEqualTo(mensagemEsperada);
    }

    @E("garantir que alteracao foi feita no banco de dados")
    public void garantirQueAlteracaoFoiFeitaNoBancoDeDados() {

        Optional<Paciente> pacienteBanco = pacienteRepository.findByCpf(requestDto.cpf());
        assertThat(pacienteBanco.get().getEmail()).isEqualTo(requestDto.newEmail());
    }




}
