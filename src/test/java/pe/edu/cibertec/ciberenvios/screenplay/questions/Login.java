package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.targets.Target;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import java.util.List;

public class Login {

    public static Question<String> titulo() {
        return Text.of(LoginPage.TITULO).describedAs("el título del login");
    }

    public static Question<String> mensajeError() {
        return actor -> {
            List<Target> errores = List.of(LoginPage.ERR_USUARIO, LoginPage.ERR_CLAVE, LoginPage.ERR_LOGIN);
            for (Target error : errores) {
                if (error.isVisibleFor(actor)) {
                    return Text.of(error).answeredBy(actor);
                }
            }
            return "";
        };
    }

    public static Question<Boolean> estaEnLogin() {
        return Visibility.of(LoginPage.TITULO).describedAs("que el login siga visible");
    }
}
