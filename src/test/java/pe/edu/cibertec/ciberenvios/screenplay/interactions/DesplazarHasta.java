package pe.edu.cibertec.ciberenvios.screenplay.interactions;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class DesplazarHasta implements Interaction {

    private final String resourceId;

    public DesplazarHasta(String resourceId) {
        this.resourceId = resourceId;
    }

    public static DesplazarHasta elId(String resourceId) {
        return instrumented(DesplazarHasta.class, resourceId);
    }

    @Override
    @Step("{0} desplaza la pantalla hasta el elemento #resourceId")
    public <T extends Actor> void performAs(T actor) {
        WebDriverFacade facade = (WebDriverFacade) BrowseTheWeb.as(actor).getDriver();
        AndroidDriver driver = (AndroidDriver) facade.getProxiedDriver();
        String selector = "new UiScrollable(new UiSelector().scrollable(true).instance(0))"
                + ".scrollIntoView(new UiSelector().resourceId(\""
                + "edu.pe.cibertec.ciberenvios:id/" + resourceId + "\"))";
        driver.findElement(AppiumBy.androidUIAutomator(selector));
    }
}
