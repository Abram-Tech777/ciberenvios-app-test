package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.DesplazarHasta;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class VolverAlInicio implements Task {

    public static VolverAlInicio desdeConstancia() {
        return instrumented(VolverAlInicio.class);
    }

    @Override
    @Step("{0} vuelve al inicio desde la constancia")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                DesplazarHasta.elId("btn_ir_inicio"),
                Click.on(ConstanciaPage.BTN_IR_INICIO),
                WaitUntil.the(InicioPage.BIENVENIDA, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
