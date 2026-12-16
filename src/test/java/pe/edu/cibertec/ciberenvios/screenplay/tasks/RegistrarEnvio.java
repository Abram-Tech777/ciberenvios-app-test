package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.DesplazarHasta;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DialogoPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroEnvioPage;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarEnvio implements Task {

    public static final String CODIGO_ENVIO = "codigoEnvio";

    private final Map<String, String> datos;

    public RegistrarEnvio(Map<String, String> datos) {
        this.datos = datos;
    }

    public static RegistrarEnvio conDatos(Map<String, String> datos) {
        return instrumented(RegistrarEnvio.class, datos);
    }

    @Override
    @Step("{0} registra un envío con los datos del formulario")
    public <T extends Actor> void performAs(T actor) {
        String destino = valor("destino");
        String peso = valor("peso");
        String servicio = valor("servicio");
        String destinatario = valor("destinatario");
        String dni = valor("dni");
        String celular = valor("celular");
        String entrega = valor("entrega");
        String direccion = valor("direccion");
        String cupon = valor("cupon");

        Target opcionServicio = "Exprés".equalsIgnoreCase(servicio)
                ? RegistroEnvioPage.OPC_EXPRES
                : RegistroEnvioPage.OPC_ESTANDAR;
        boolean domicilio = "Entrega a domicilio".equalsIgnoreCase(entrega);

        actor.attemptsTo(
                WaitUntil.the(InicioPage.BTN_ENVIAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(InicioPage.BTN_ENVIAR),
                WaitUntil.the(RegistroEnvioPage.DESTINO, isVisible()).forNoMoreThan(10).seconds()
        );

        actor.attemptsTo(
                Click.on(RegistroEnvioPage.DESTINO),
                WaitUntil.the(RegistroEnvioPage.opcionDestino(destino), isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroEnvioPage.opcionDestino(destino))
        );
        escribir(actor, RegistroEnvioPage.PESO, peso);
        actor.attemptsTo(
                OcultarTeclado.siEstaVisible(),
                Click.on(opcionServicio),
                Click.on(RegistroEnvioPage.BTN_CONTINUAR),
                WaitUntil.the(RegistroEnvioPage.DESTINATARIO, isVisible()).forNoMoreThan(10).seconds()
        );

        escribir(actor, RegistroEnvioPage.DESTINATARIO, destinatario);
        escribir(actor, RegistroEnvioPage.DNI, dni);
        escribir(actor, RegistroEnvioPage.CELULAR, celular);
        actor.attemptsTo(OcultarTeclado.siEstaVisible());

        if (domicilio) {
            actor.attemptsTo(
                    DesplazarHasta.elId("opc_domicilio"),
                    Click.on(RegistroEnvioPage.OPC_DOMICILIO),
                    DesplazarHasta.elId("inp_direccion"),
                    WaitUntil.the(RegistroEnvioPage.DIRECCION, isVisible()).forNoMoreThan(10).seconds()
            );
            escribir(actor, RegistroEnvioPage.DIRECCION, direccion);
            actor.attemptsTo(OcultarTeclado.siEstaVisible());
        } else {
            actor.attemptsTo(Click.on(RegistroEnvioPage.OPC_AGENCIA));
        }

        actor.attemptsTo(
                Click.on(RegistroEnvioPage.BTN_CONTINUAR),
                WaitUntil.the(RegistroEnvioPage.RESUMEN_RUTA, isVisible()).forNoMoreThan(10).seconds()
        );

        if (!cupon.isEmpty()) {
            actor.attemptsTo(DesplazarHasta.elId("inp_cupon"));
            escribir(actor, RegistroEnvioPage.CUPON, cupon);
            actor.attemptsTo(
                    OcultarTeclado.siEstaVisible(),
                    DesplazarHasta.elId("btn_aplicar"),
                    Click.on(RegistroEnvioPage.BTN_APLICAR),
                    WaitUntil.the(RegistroEnvioPage.CUPON_APLICADO, isVisible()).forNoMoreThan(10).seconds()
            );
        }

        actor.attemptsTo(
                DesplazarHasta.elId("opc_yape"),
                Click.on(RegistroEnvioPage.OPC_YAPE),
                Click.on(RegistroEnvioPage.BTN_CONTINUAR),
                WaitUntil.the(DialogoPage.ACEPTAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DialogoPage.ACEPTAR),
                WaitUntil.the(ConstanciaPage.CODIGO, isVisible()).forNoMoreThan(15).seconds()
        );

        String codigo = ConstanciaPage.CODIGO.resolveFor(actor).getText().trim();
        actor.remember(CODIGO_ENVIO, codigo);
    }

    private String valor(String clave) {
        return datos.getOrDefault(clave, "");
    }

    private <T extends Actor> void escribir(T actor, Target campo, String valor) {
        actor.attemptsTo(Clear.field(campo));
        if (valor != null && !valor.isEmpty()) {
            actor.attemptsTo(Enter.theValue(valor).into(campo));
        }
    }
}
