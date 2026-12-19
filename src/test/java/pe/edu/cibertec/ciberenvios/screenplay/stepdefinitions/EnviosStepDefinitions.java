package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Constancia;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Detalle;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IngresarACiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class EnviosStepDefinitions {

    @Given("que {actor} ingresó a CiberEnvíos")
    public void ingresoACiberEnvios(Actor actor) {
        actor.attemptsTo(IngresarACiberEnvios.conCredencialesDeAna());
    }

    @When("registra un envío con los siguientes datos")
    public void registraUnEnvio(Map<String, String> datos) {
        theActorInTheSpotlight().attemptsTo(
                RegistrarEnvio.conDatos(
                        datos.get("destino"),
                        datos.get("peso"),
                        datos.get("servicio"),
                        datos.get("destinatario"),
                        datos.get("dni"),
                        datos.get("celular"),
                        datos.get("entrega"),
                        datos.get("direccion"),
                        datos.get("cupon"),
                        datos.get("pago")
                )
        );
    }

    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirUnaConstanciaPor(String monto) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Constancia.monto()).isEqualTo(monto)
        );
        String codigo = Constancia.codigo().answeredBy(theActorInTheSpotlight());
        theActorInTheSpotlight().remember("codigoEnvio", codigo);
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaElEnvioConElCodigoRecibido() {
        String codigo = theActorInTheSpotlight().recall("codigoEnvio");
        theActorInTheSpotlight().attemptsTo(RastrearEnvio.conCodigo(codigo));
    }

    @Then("el envío debería estar {string}")
    public void elEnvioDeberiaEstar(String estado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Detalle.estado()).isEqualTo(estado)
        );
    }

    @Then("el detalle debería mostrar el código de la constancia")
    public void elDetalleDeberiaMostrarElCodigoDeLaConstancia() {
        String codigo = theActorInTheSpotlight().recall("codigoEnvio");
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Detalle.codigo()).isEqualTo(codigo)
        );
    }

    @Then("debería ver el mapa de la ruta")
    public void deberiaVerElMapaDeLaRuta() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(DetallePage.MAPA).isDisplayed()
        );
    }
}