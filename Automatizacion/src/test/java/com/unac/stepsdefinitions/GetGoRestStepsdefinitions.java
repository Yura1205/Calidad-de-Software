package com.unac.stepsdefinitions;

import com.unac.apis.GoRestApi;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class GetGoRestStepsdefinitions {
    @Given("dado que se establece la url base {string}")
    public void dadoQueSeEstableceLaUrlBase(String baseUrl) {
        GoRestApi.setBaseUrl(baseUrl);
        //throw new io.cucumber.java.PendingException();
    }

    @When("se consulta un endpoint especifico {string} por id {string}")
    public void seConsultaUnEndpointEspecificoPorId(String endPoint, String idUser) {
        GoRestApi.executionGetToken(endPoint,idUser);
        //throw new io.cucumber.java.PendingException();
    }

    @Then("se valida que el status code {int} y que la respuesta contenga el nombre {string}")
    public void seValidaQueElStatusCodeYQueLaRespuestaContengaElNombre(Integer statusCode, String name) {
        GoRestApi.validateResponse(statusCode,name);
        //throw new io.cucumber.java.PendingException();
    }

}
