package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

public class EstaEnLogin {

    public static Question<Boolean> visible() {
        return Visibility.of(LoginPage.TITULO).describedAs("el título de login visible");
    }
}