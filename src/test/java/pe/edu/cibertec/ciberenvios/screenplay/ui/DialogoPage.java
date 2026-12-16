package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class DialogoPage {

    public static final Target ACEPTAR = Target.the("botón aceptar del diálogo")
            .located(AppiumBy.id("android:id/button1"));
}
