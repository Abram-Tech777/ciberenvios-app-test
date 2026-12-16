package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

public class Inicio {

    public static Question<String> saludo() {
        return Text.of(InicioPage.BIENVENIDA).describedAs("el saludo de bienvenida en el inicio");
    }
}
