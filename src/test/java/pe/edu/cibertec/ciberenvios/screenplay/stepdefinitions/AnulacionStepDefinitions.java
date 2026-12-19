package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Detalle;
import pe.edu.cibertec.ciberenvios.screenplay.questions.MensajeDeAnulacion;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvioCompleto;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvioDesdeInicio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class AnulacionStepDefinitions {

    @When("rastrea el envío recién registrado")
    public void rastreaElEnvioRecienRegistrado() {
        String codigo = theActorInTheSpotlight().recall("codigoEnvio");
        theActorInTheSpotlight().attemptsTo(RastrearEnvioCompleto.conCodigo(codigo));
    }

    @When("rastrea el envío con el código {string}")
    public void rastreaElEnvioConElCodigo(String codigo) {
        theActorInTheSpotlight().attemptsTo(RastrearEnvioDesdeInicio.conCodigo(codigo));
    }

    @When("anula el envío aceptando el diálogo")
    public void anulaElEnvioAceptandoElDialogo() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.aceptandoDialogo());
    }

    @Then("el estado del envío debería ser {string}")
    public void elEstadoDelEnvioDeberiaSer(String estado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Detalle.estado()).isEqualTo(estado)
        );
    }

    @When("intenta anular el envío")
    public void intentaAnularElEnvio() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetallePage.BOTON_ANULAR, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(DetallePage.BOTON_ANULAR)
        );
    }

    @Then("debería ver el mensaje de anulación {string}")
    public void deberiaVerElMensajeDeAnulacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeDeAnulacion.texto()).isEqualTo(mensaje)
        );
    }

    @Then("el estado del envío debería seguir siendo {string}")
    public void elEstadoDelEnvioDeberiaSeguirSiendo(String estado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Detalle.estado()).isEqualTo(estado)
        );
    }
}