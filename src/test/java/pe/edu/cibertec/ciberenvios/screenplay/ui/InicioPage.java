package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class InicioPage {

    public static final Target BIENVENIDA = Target.the("saludo de bienvenida")
            .located(AppiumBy.id("lbl_bienvenida"));

    public static final Target CODIGO = Target.the("campo código de rastreo")
            .located(AppiumBy.id("inp_codigo"));

    public static final Target BTN_RASTREAR = Target.the("botón rastrear")
            .located(AppiumBy.id("btn_rastrear"));

    public static final Target BTN_ENVIAR = Target.the("botón enviar paquete")
            .located(AppiumBy.id("btn_enviar"));

    public static final Target ERR_RASTREO = Target.the("error de rastreo")
            .located(AppiumBy.id("err_rastreo"));
}
