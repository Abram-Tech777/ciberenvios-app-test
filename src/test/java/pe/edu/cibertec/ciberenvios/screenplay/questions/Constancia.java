package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;

public class Constancia {

    public static Question<String> monto() {
        return Text.of(ConstanciaPage.MONTO).describedAs("el monto de la constancia");
    }

    public static Question<String> codigo() {
        return Text.of(ConstanciaPage.CODIGO).describedAs("el código de la constancia");
    }
}
