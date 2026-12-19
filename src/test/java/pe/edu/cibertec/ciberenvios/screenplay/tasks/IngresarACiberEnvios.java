package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.thucydides.core.webdriver.WebDriverFacade;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IngresarACiberEnvios implements Task {

    public static IngresarACiberEnvios conCredencialesDeAna() {
        return instrumented(IngresarACiberEnvios.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(LoginPage.CAMPO_USUARIO, isVisible()).forNoMoreThan(15).seconds(),
                Enter.theValue("ana").into(LoginPage.CAMPO_USUARIO),
                Enter.theValue("Cibertec123").into(LoginPage.CAMPO_CLAVE)
        );

        WebDriverFacade facade = (WebDriverFacade) BrowseTheWeb.as(actor).getDriver();
        AndroidDriver driver = (AndroidDriver) facade.getProxiedDriver();

        try {
            driver.executeScript("mobile: hideKeyboard");
        } catch (Exception ignored) {
        }

        try {
            long inicio = System.currentTimeMillis();
            while (System.currentTimeMillis() - inicio < 3000) {
                Boolean shown = (Boolean) driver.executeScript("mobile: isKeyboardShown");
                if (Boolean.FALSE.equals(shown)) break;
                Thread.sleep(200);
            }
        } catch (Exception ignored) {
        }

        driver.findElement(
                io.appium.java_client.AppiumBy.id("edu.pe.cibertec.ciberenvios:id/btn_ingresar")
        ).click();

        actor.attemptsTo(
                WaitUntil.the(InicioPage.SALUDO, isVisible()).forNoMoreThan(20).seconds()
        );
    }
}