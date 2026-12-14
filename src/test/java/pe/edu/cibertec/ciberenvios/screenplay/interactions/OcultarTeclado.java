package pe.edu.cibertec.ciberenvios.screenplay.interactions;

import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class OcultarTeclado implements Interaction {

    public static OcultarTeclado siEstaVisible() {
        return instrumented(OcultarTeclado.class);
    }

    @Override
    @Step("{0} oculta el teclado")
    public <T extends Actor> void performAs(T actor) {
        WebDriverFacade facade = (WebDriverFacade) BrowseTheWeb.as(actor).getDriver();
        AndroidDriver driver = (AndroidDriver) facade.getProxiedDriver();
        if (driver.isKeyboardShown()) {
            driver.hideKeyboard();
        }
    }
}
