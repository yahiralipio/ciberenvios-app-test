package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RastrearEnvioDesdeInicio implements Task {

    private final String codigo;

    public RastrearEnvioDesdeInicio(String codigo) {
        this.codigo = codigo;
    }

    public static RastrearEnvioDesdeInicio conCodigo(String codigo) {
        return instrumented(RastrearEnvioDesdeInicio.class, codigo);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(InicioPage.CAMPO_CODIGO, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(codigo).into(InicioPage.CAMPO_CODIGO),
                OcultarTeclado.siEstaVisible(),
                Click.on(InicioPage.BOTON_RASTREAR)
        );
    }
}