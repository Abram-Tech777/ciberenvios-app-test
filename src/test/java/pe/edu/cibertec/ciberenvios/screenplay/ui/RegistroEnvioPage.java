package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class RegistroEnvioPage {

    public static final Target DESTINO = Target.the("selector de destino")
            .located(AppiumBy.id("spn_destino"));

    public static final Target PESO = Target.the("campo peso")
            .located(AppiumBy.id("inp_peso"));

    public static final Target OPC_ESTANDAR = Target.the("opción servicio estándar")
            .located(AppiumBy.id("opc_estandar"));

    public static final Target OPC_EXPRES = Target.the("opción servicio exprés")
            .located(AppiumBy.id("opc_expres"));

    public static final Target DESTINATARIO = Target.the("campo destinatario")
            .located(AppiumBy.id("inp_destinatario"));

    public static final Target DNI = Target.the("campo DNI")
            .located(AppiumBy.id("inp_dni"));

    public static final Target CELULAR = Target.the("campo celular")
            .located(AppiumBy.id("inp_celular"));

    public static final Target OPC_AGENCIA = Target.the("opción recojo en agencia")
            .located(AppiumBy.id("opc_agencia"));

    public static final Target OPC_DOMICILIO = Target.the("opción entrega a domicilio")
            .located(AppiumBy.id("opc_domicilio"));

    public static final Target DIRECCION = Target.the("campo dirección")
            .located(AppiumBy.id("inp_direccion"));

    public static final Target RESUMEN_RUTA = Target.the("resumen de ruta del paso de pago")
            .located(AppiumBy.id("lbl_resumen_ruta"));

    public static final Target CUPON = Target.the("campo cupón")
            .located(AppiumBy.id("inp_cupon"));

    public static final Target BTN_APLICAR = Target.the("botón aplicar cupón")
            .located(AppiumBy.id("btn_aplicar"));

    public static final Target CUPON_APLICADO = Target.the("mensaje de cupón aplicado")
            .located(AppiumBy.id("lbl_cupon_aplicado"));

    public static final Target OPC_YAPE = Target.the("opción pago Yape")
            .located(AppiumBy.id("opc_yape"));

    public static final Target BTN_CONTINUAR = Target.the("botón continuar del registro")
            .located(AppiumBy.id("btn_continuar"));

    public static Target opcionDestino(String destino) {
        return Target.the("opción de destino " + destino)
                .located(AppiumBy.androidUIAutomator(
                        "new UiSelector().resourceId(\"edu.pe.cibertec.ciberenvios:id/lbl_spinner_opcion\").text(\""
                                + destino + "\")"));
    }
}
