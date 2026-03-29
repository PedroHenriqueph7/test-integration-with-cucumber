package org.aula.testIntegrationWithCucumber;

import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.Quando;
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

public class BuscarInfoPacienteStep {

    @Autowired
    private TestRestTemplate testRestTemplate;

    private ResponseEntity<Object> responseError;

    // Cenário de Erro: Tentativa de busca de um usuario com id invalido

    @Quando("eu tentar buscar um paciente por um id invalido {long}")
    public void euTentarBuscarUmPacientePorUmIdInvalido(Long id) throws URISyntaxException {

        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");

        HttpEntity<Long> request = new HttpEntity<>(id, headers);

        responseError = testRestTemplate.exchange(
                new URI("/pacientes/"+ id),
                HttpMethod.GET,
                request,
                Object.class
        );
    }

    @Então("verifico se retorno o status recomendado {int}")
    public void  verificoSeRetornoOStatusRecomendado(int statusCode) {

        assertThat(responseError.getStatusCode().value()).isEqualTo(statusCode);
    }

    @E("a resposta deve conter a mensagem {string}")
    public void aRespostaDeveConterAMensagem(String mensagem) {
        Map<String, Object> body = (Map<String, Object>) responseError.getBody();
        assertThat(body.get("message").toString()).contains(mensagem);
    }
}
