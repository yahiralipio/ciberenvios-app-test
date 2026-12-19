package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class RegistroPage {

    public static final Target SPINNER_DESTINO = Target.the("selector de destino")
            .located(AppiumBy.id("spn_destino"));

    public static final Target CAMPO_PESO = Target.the("campo peso")
            .located(AppiumBy.id("inp_peso"));

    public static final Target OPCION_ESTANDAR = Target.the("opción estándar")
            .located(AppiumBy.id("opc_estandar"));

    public static final Target OPCION_EXPRES = Target.the("opción exprés")
            .located(AppiumBy.id("opc_expres"));

    public static final Target BOTON_CONTINUAR = Target.the("botón continuar")
            .located(AppiumBy.id("btn_continuar"));

    public static final Target CAMPO_DESTINATARIO = Target.the("campo destinatario")
            .located(AppiumBy.id("inp_destinatario"));

    public static final Target CAMPO_DNI = Target.the("campo DNI")
            .located(AppiumBy.id("inp_dni"));

    public static final Target CAMPO_CELULAR = Target.the("campo celular")
            .located(AppiumBy.id("inp_celular"));

    public static final Target OPCION_AGENCIA = Target.the("opción agencia")
            .located(AppiumBy.id("opc_agencia"));

    public static final Target OPCION_DOMICILIO = Target.the("opción domicilio")
            .located(AppiumBy.id("opc_domicilio"));

    public static final Target CAMPO_DIRECCION = Target.the("campo dirección")
            .located(AppiumBy.id("inp_direccion"));

    public static final Target CAMPO_CUPON = Target.the("campo cupón")
            .located(AppiumBy.id("inp_cupon"));

    public static final Target BOTON_APLICAR = Target.the("botón aplicar cupón")
            .located(AppiumBy.id("btn_aplicar"));

    public static final Target OPCION_YAPE = Target.the("opción Yape")
            .located(AppiumBy.id("opc_yape"));

    public static final Target OPCION_TARJETA = Target.the("opción tarjeta")
            .located(AppiumBy.id("opc_tarjeta"));

    public static final Target OPCION_EFECTIVO = Target.the("opción efectivo")
            .located(AppiumBy.id("opc_efectivo"));

    public static final Target RESUMEN_TOTAL = Target.the("total del resumen")
            .located(AppiumBy.id("lbl_resumen_total"));

    public static final Target DIALOGO_ACEPTAR = Target.the("botón aceptar del diálogo")
            .located(AppiumBy.id("android:id/button1"));

    public static Target opcionSpinner(String texto) {
        return Target.the("opción " + texto)
                .located(AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"" + texto + "\")"));
    }
}