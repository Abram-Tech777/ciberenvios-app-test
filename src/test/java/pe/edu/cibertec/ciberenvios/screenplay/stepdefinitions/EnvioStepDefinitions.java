package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.DesplazarHasta;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Constancia;
import pe.edu.cibertec.ciberenvios.screenplay.questions.DetalleEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.VolverAlInicio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EnvioStepDefinitions {

    @When("registra un envío con los siguientes datos")
    public void registraUnEnvioConLosSiguientesDatos(DataTable datos) {
        Map<String, String> valores = datos.asMap(String.class, String.class);
        theActorInTheSpotlight().attemptsTo(
                RegistrarEnvio.conDatos(valores)
        );
    }

    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirUnaConstanciaPor(String monto) {
        theActorInTheSpotlight().attemptsTo(
                DesplazarHasta.elId("lbl_monto"),
                WaitUntil.the(ConstanciaPage.MONTO, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(Constancia.monto()).isEqualTo(monto)
        );
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaElEnvioConElCodigoRecibido() {
        Actor actor = theActorInTheSpotlight();
        String codigo = actor.recall(RegistrarEnvio.CODIGO_ENVIO);
        actor.attemptsTo(
                VolverAlInicio.desdeConstancia(),
                RastrearEnvio.conCodigo(codigo)
        );
    }

    @When("rastrea el envío con el código {string}")
    public void rastreaElEnvioConElCodigo(String codigo) {
        theActorInTheSpotlight().attemptsTo(
                RastrearEnvio.conCodigo(codigo)
        );
    }

    @Then("el envío debería estar {string}")
    public void elEnvioDeberiaEstar(String estado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetalleEnvioPage.ESTADO, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(DetalleEnvio.estado()).isEqualTo(estado)
        );
    }

    @And("el detalle debería mostrar el código de la constancia")
    public void elDetalleDeberiaMostrarElCodigoDeLaConstancia() {
        Actor actor = theActorInTheSpotlight();
        String codigo = actor.recall(RegistrarEnvio.CODIGO_ENVIO);
        actor.attemptsTo(
                WaitUntil.the(DetalleEnvioPage.CODIGO, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(DetalleEnvio.codigo()).isEqualTo(codigo)
        );
    }

    @And("debería ver el mapa de la ruta")
    public void deberiaVerElMapaDeLaRuta() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetalleEnvioPage.MAPA, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(DetalleEnvio.mapaVisible()).isTrue()
        );
    }
}
