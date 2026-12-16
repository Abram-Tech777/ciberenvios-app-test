package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class IngresarCredenciales implements Task {

    private final String usuario;
    private final String clave;

    public IngresarCredenciales(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    public static IngresarCredenciales con(String usuario, String clave) {
        return instrumented(IngresarCredenciales.class, usuario, clave);
    }

    @Override
    @Step("{0} ingresa sus credenciales")
    public <T extends Actor> void performAs(T actor) {
        escribir(actor, LoginPage.USUARIO, usuario);
        escribir(actor, LoginPage.CLAVE, clave);
        actor.attemptsTo(
                OcultarTeclado.siEstaVisible(),
                Click.on(LoginPage.BTN_INGRESAR)
        );
    }

    private <T extends Actor> void escribir(T actor, Target campo, String valor) {
        actor.attemptsTo(Clear.field(campo));
        if (valor != null && !valor.isEmpty()) {
            actor.attemptsTo(Enter.theValue(valor).into(campo));
        }
    }
}
