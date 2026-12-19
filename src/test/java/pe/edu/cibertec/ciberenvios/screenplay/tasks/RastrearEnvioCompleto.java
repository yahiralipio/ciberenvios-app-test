package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RastrearEnvioCompleto implements Task {

    private final String codigo;

    public RastrearEnvioCompleto(String codigo) {
        this.codigo = codigo;
    }

    public static RastrearEnvioCompleto conCodigo(String codigo) {
        return instrumented(RastrearEnvioCompleto.class, codigo);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            actor.attemptsTo(
                    WaitUntil.the(ConstanciaPage.BOTON_IR_INICIO, isVisible()).forNoMoreThan(3).seconds(),
                    Click.on(ConstanciaPage.BOTON_IR_INICIO)
            );
        } catch (Exception ignored) {
        }


        actor.attemptsTo(
                WaitUntil.the(InicioPage.TARJETA_ACTIVO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(InicioPage.TARJETA_ACTIVO)
        );
    }
}