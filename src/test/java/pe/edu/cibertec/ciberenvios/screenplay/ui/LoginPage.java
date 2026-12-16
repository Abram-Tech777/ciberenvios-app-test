package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    public static final Target TITULO = Target.the("título del login")
            .located(AppiumBy.id("lbl_titulo_login"));

    public static final Target USUARIO = Target.the("campo usuario")
            .located(AppiumBy.id("inp_usuario"));

    public static final Target CLAVE = Target.the("campo contraseña")
            .located(AppiumBy.id("inp_clave"));

    public static final Target BTN_INGRESAR = Target.the("botón ingresar")
            .located(AppiumBy.id("btn_ingresar"));

    public static final Target ERR_USUARIO = Target.the("error de usuario")
            .located(AppiumBy.id("err_usuario"));

    public static final Target ERR_CLAVE = Target.the("error de contraseña")
            .located(AppiumBy.id("err_clave"));

    public static final Target ERR_LOGIN = Target.the("error de credenciales")
            .located(AppiumBy.id("err_login"));
}
