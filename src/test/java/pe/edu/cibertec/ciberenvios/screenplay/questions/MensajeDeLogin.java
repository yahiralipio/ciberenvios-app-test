package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import java.util.Arrays;
import java.util.List;

public class MensajeDeLogin {

    public static Question<String> texto() {
        return actor -> {
            List<net.serenitybdd.screenplay.targets.Target> candidatos = Arrays.asList(
                    LoginPage.ERR_USUARIO,
                    LoginPage.ERR_CLAVE,
                    LoginPage.ERR_LOGIN
            );
            for (net.serenitybdd.screenplay.targets.Target t : candidatos) {
                try {
                    String valor = Text.of(t).answeredBy(actor);
                    if (valor != null && !valor.trim().isEmpty()) {
                        return valor.trim();
                    }
                } catch (Exception ignored) {
                }
            }
            return "";
        };
    }
}