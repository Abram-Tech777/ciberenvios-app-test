package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.DetalleEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IntentarAnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;

public class AnulacionStepDefinitions {

    @When("anula el envío aceptando la confirmación")
    public void anulaElEnvioAceptandoLaConfirmacion() {
        theActorInTheSpotlight().attemptsTo(
                AnularEnvio.aceptandoConfirmacion()
        );
    }

    @When("intenta anular el envío")
    public void intentaAnularElEnvio() {
        theActorInTheSpotlight().attemptsTo(
                IntentarAnularEnvio.sinConfirmacion()
        );
    }

    @Then("debería ver el mensaje de anulación {string}")
    public void deberiaVerElMensajeDeAnulacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetalleEnvioPage.ERR_ANULAR, containsText(mensaje)).forNoMoreThan(10).seconds(),
                Ensure.that(DetalleEnvio.mensajeAnulacion()).isEqualTo(mensaje)
        );
    }

    @And("el envío debería mantener el estado {string}")
    public void elEnvioDeberiaMantenerElEstado(String estado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(DetalleEnvio.estado()).isEqualTo(estado)
        );
    }
}
