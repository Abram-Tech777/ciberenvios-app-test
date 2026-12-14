package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.ParameterType;
import io.cucumber.java.Scenario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Hooks {

    private static final Logger LOG = LoggerFactory.getLogger(Hooks.class);

    @Before(order = 0)
    public void prepararEscenario(Scenario scenario) {
        OnStage.setTheStage(new OnlineCast());
        LOG.info("Iniciando escenario {}", scenario.getName());
    }

    @After
    public void cerrarEscenario(Scenario scenario) {
        LOG.info("Escenario {} terminó con estado {}", scenario.getName(), scenario.getStatus());
        OnStage.drawTheCurtain();
    }

    @ParameterType("[A-Z][a-záéíóúñ]+")
    public Actor actor(String nombre) {
        return OnStage.theActorCalled(nombre);
    }
}
