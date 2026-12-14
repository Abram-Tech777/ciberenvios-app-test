package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AbrirCiberEnvios implements Task {

    public static AbrirCiberEnvios enElLogin() {
        return instrumented(AbrirCiberEnvios.class);
    }

    @Override
    @Step("{0} abre CiberEnvíos")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(LoginPage.TITULO, isVisible()).forNoMoreThan(30).seconds()
        );
    }
}
