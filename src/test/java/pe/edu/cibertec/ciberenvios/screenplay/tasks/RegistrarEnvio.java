package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarEnvio implements Task {

    private final String destino;
    private final String peso;
    private final String servicio;
    private final String destinatario;
    private final String dni;
    private final String celular;
    private final String entrega;
    private final String direccion;
    private final String cupon;
    private final String pago;

    public RegistrarEnvio(String destino, String peso, String servicio, String destinatario,
                          String dni, String celular, String entrega, String direccion,
                          String cupon, String pago) {
        this.destino = destino;
        this.peso = peso;
        this.servicio = servicio;
        this.destinatario = destinatario;
        this.dni = dni;
        this.celular = celular;
        this.entrega = entrega;
        this.direccion = direccion;
        this.cupon = cupon;
        this.pago = pago;
    }

    public static RegistrarEnvio conDatos(String destino, String peso, String servicio,
                                          String destinatario, String dni, String celular,
                                          String entrega, String direccion, String cupon,
                                          String pago) {
        return instrumented(RegistrarEnvio.class, destino, peso, servicio, destinatario,
                dni, celular, entrega, direccion, cupon, pago);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(InicioPage.BOTON_ENVIAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(InicioPage.BOTON_ENVIAR),

                WaitUntil.the(RegistroPage.SPINNER_DESTINO, isVisible()).forNoMoreThan(20).seconds(),
                Click.on(RegistroPage.SPINNER_DESTINO),
                WaitUntil.the(RegistroPage.opcionSpinner(destino), isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroPage.opcionSpinner(destino)),
                Enter.theValue(peso).into(RegistroPage.CAMPO_PESO),
                OcultarTeclado.siEstaVisible(),
                Click.on(servicio.equalsIgnoreCase("Exprés")
                        ? RegistroPage.OPCION_EXPRES
                        : RegistroPage.OPCION_ESTANDAR),
                Click.on(RegistroPage.BOTON_CONTINUAR),

                WaitUntil.the(RegistroPage.CAMPO_DESTINATARIO, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(destinatario).into(RegistroPage.CAMPO_DESTINATARIO),
                OcultarTeclado.siEstaVisible(),
                Enter.theValue(dni).into(RegistroPage.CAMPO_DNI),
                OcultarTeclado.siEstaVisible(),
                Enter.theValue(celular).into(RegistroPage.CAMPO_CELULAR),
                OcultarTeclado.siEstaVisible(),
                Click.on(entrega.equalsIgnoreCase("Entrega a domicilio")
                        ? RegistroPage.OPCION_DOMICILIO
                        : RegistroPage.OPCION_AGENCIA),

                WaitUntil.the(RegistroPage.CAMPO_DIRECCION, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(direccion).into(RegistroPage.CAMPO_DIRECCION),
                OcultarTeclado.siEstaVisible(),
                Click.on(RegistroPage.BOTON_CONTINUAR),

                WaitUntil.the(RegistroPage.CAMPO_CUPON, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(cupon).into(RegistroPage.CAMPO_CUPON),
                OcultarTeclado.siEstaVisible(),
                Click.on(RegistroPage.BOTON_APLICAR),
                WaitUntil.the(RegistroPage.OPCION_YAPE, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroPage.OPCION_YAPE),
                Click.on(RegistroPage.BOTON_CONTINUAR),
                WaitUntil.the(RegistroPage.DIALOGO_ACEPTAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroPage.DIALOGO_ACEPTAR)
        );
    }
}