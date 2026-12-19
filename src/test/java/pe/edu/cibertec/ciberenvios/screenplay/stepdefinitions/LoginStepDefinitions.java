package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.EstaEnLogin;
import pe.edu.cibertec.ciberenvios.screenplay.questions.MensajeDeLogin;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.Login;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class LoginStepDefinitions {

    @Given("que {actor} está en la pantalla de login")
    public void elActorEstaEnLogin(Actor actor) {
        actor.attemptsTo(AbrirCiberEnvios.enElLogin());
    }

    @When("ingresa usuario {string} y contraseña {string}")
    public void ingresaUsuarioYClave(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(Login.conCredenciales(usuario, clave));
    }

    @Then("debería ver el saludo {string}")
    public void deberiaVerElSaludo(String saludo) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(InicioPage.SALUDO).hasText(saludo)
        );
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeDeLogin.texto()).isEqualTo(mensaje)
        );
    }

    @Then("debería permanecer en la pantalla de login")
    public void deberiaPermanecerEnLogin() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(EstaEnLogin.visible()).isTrue()
        );
    }
}