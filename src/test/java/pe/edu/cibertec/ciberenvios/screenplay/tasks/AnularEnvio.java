package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DialogoPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnularEnvio implements Task {

    public static AnularEnvio aceptandoConfirmacion() {
        return instrumented(AnularEnvio.class);
    }

    @Override
    @Step("{0} anula el envío aceptando la confirmación")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DetalleEnvioPage.BTN_ANULAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DetalleEnvioPage.BTN_ANULAR),
                WaitUntil.the(DialogoPage.ACEPTAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DialogoPage.ACEPTAR),
                WaitUntil.the(DetalleEnvioPage.ESTADO, containsText("Anulado")).forNoMoreThan(10).seconds()
        );
    }
}
