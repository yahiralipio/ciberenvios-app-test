package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

public class MensajeDeAnulacion {

    public static Question<String> texto() {
        return Text.of(DetallePage.ERROR_ANULAR).describedAs("el mensaje de error al anular");
    }
}