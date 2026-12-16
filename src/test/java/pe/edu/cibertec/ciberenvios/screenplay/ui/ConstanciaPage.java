package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class ConstanciaPage {

    public static final Target REGISTRADO = Target.the("título de envío registrado")
            .located(AppiumBy.id("lbl_envio_registrado"));

    public static final Target CODIGO = Target.the("código de la constancia")
            .located(AppiumBy.id("lbl_codigo"));

    public static final Target MONTO = Target.the("monto de la constancia")
            .located(AppiumBy.id("lbl_monto"));

    public static final Target BTN_IR_INICIO = Target.the("botón ir al inicio")
            .located(AppiumBy.id("btn_ir_inicio"));
}
