package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.thucydides.core.webdriver.WebDriverFacade;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import java.util.HashMap;
import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnularEnvio implements Task {

    public static AnularEnvio aceptandoDialogo() {
        return instrumented(AnularEnvio.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriverFacade facade = (WebDriverFacade) BrowseTheWeb.as(actor).getDriver();
        AndroidDriver driver = (AndroidDriver) facade.getProxiedDriver();

        try {
            Map<String, Object> scrollParams = new HashMap<>();
            scrollParams.put("strategy", "id");
            scrollParams.put("selector", "edu.pe.cibertec.ciberenvios:id/btn_anular");
            scrollParams.put("maxSwipes", 10);
            driver.executeScript("mobile: scroll", scrollParams);
        } catch (Exception ignored) {
        }

        actor.attemptsTo(
                WaitUntil.the(DetallePage.BOTON_ANULAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DetallePage.BOTON_ANULAR),
                WaitUntil.the(DetallePage.DIALOGO_ACEPTAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DetallePage.DIALOGO_ACEPTAR)
        );
    }
}