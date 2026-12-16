package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Inicio;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Login;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IngresarCredenciales;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AccesoStepDefinitions {

    @Given("que {actor} ingresó a CiberEnvíos")
    public void ingresoACiberEnvios(Actor actor) {
        actor.attemptsTo(
                AbrirCiberEnvios.enElLogin(),
                IniciarSesion.comoAna()
        );
    }

    @When("ingresa con el usuario {string} y la contraseña {string}")
    public void ingresaConElUsuarioYLaClave(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.conCredenciales(usuario, clave)
        );
    }

    @When("intenta ingresar con el usuario {string} y la contraseña {string}")
    public void intentaIngresarConElUsuarioYLaClave(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(
                IngresarCredenciales.con(usuario, clave)
        );
    }

    @Then("debería ver el saludo {string}")
    public void deberiaVerElSaludo(String saludo) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(InicioPage.BIENVENIDA, isVisible()).forNoMoreThan(15).seconds(),
                Ensure.that(Inicio.saludo()).isEqualTo(saludo)
        );
    }

    @Then("debería ver el mensaje de error de login {string}")
    public void deberiaVerElMensajeDeErrorDeLogin(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(errorEsperado(mensaje), isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(Login.mensajeError()).isEqualTo(mensaje)
        );
    }

    private net.serenitybdd.screenplay.targets.Target errorEsperado(String mensaje) {
        if (mensaje.startsWith("El usuario")) {
            return LoginPage.ERR_USUARIO;
        }
        if (mensaje.startsWith("La contraseña")) {
            return LoginPage.ERR_CLAVE;
        }
        return LoginPage.ERR_LOGIN;
    }

    @Then("debería permanecer en el login")
    public void deberiaPermanecerEnElLogin() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.estaEnLogin()).isTrue()
        );
    }
}
