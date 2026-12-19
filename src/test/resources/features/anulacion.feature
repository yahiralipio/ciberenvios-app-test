@anulacion
Feature: Anulación de envíos

  Background:
    Given que Ana ingresó a CiberEnvíos

  Scenario: Anulación exitosa
    When registra un envío con los siguientes datos
      | destino | Cusco |
      | peso | 2.3 |
      | servicio | Exprés |
      | destinatario | Pedro Salas |
      | dni | 45678912 |
      | celular | 987654321 |
      | entrega | Entrega a domicilio |
      | direccion | Av. El Sol 315 |
      | cupon | ENVIO10 |
      | pago | Yape |
    And rastrea el envío recién registrado
    And anula el envío aceptando el diálogo
    Then el estado del envío debería ser "Anulado"

  Scenario Outline: Envíos que no se pueden anular
    When rastrea el envío con el código "<codigo>"
    And intenta anular el envío
    Then debería ver el mensaje de anulación "<mensaje>"
    And el estado del envío debería seguir siendo "<estado>"

    Examples:
      | codigo     | mensaje                                  | estado     |
      | ENV-204518 | Solo se puede anular un envío registrado | En camino  |
      | ENV-198342 | Solo se puede anular un envío registrado | Entregado  |
      | ENV-201877 | El envío ya está anulado                 | Anulado    |