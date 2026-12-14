package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Login;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class InicioStepDefinitions {

    @Given("que {actor} abre CiberEnvíos")
    public void abreCiberEnvios(Actor actor) {
        actor.attemptsTo(AbrirCiberEnvios.enElLogin());
    }

    @Then("debería ver el título {string}")
    public void deberiaVerElTitulo(String titulo) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.titulo()).isEqualTo(titulo)
        );
    }
}
