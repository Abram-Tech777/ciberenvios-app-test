@anulacion
Feature: Anulación de envíos

  Background:
    Given que Ana ingresó a CiberEnvíos

  Scenario: Anular un envío registrado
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
    Then debería recibir una constancia por "S/ 33.30"
    When rastrea el envío con el código recibido
    Then el envío debería estar "Registrado"
    When anula el envío aceptando la confirmación
    Then el envío debería estar "Anulado"

  Scenario Outline: No se pueden anular envíos no registrados
    When rastrea el envío con el código "<codigo>"
    Then el envío debería estar "<estado>"
    When intenta anular el envío
    Then debería ver el mensaje de anulación "<mensaje>"
    And el envío debería mantener el estado "<estado>"

    Examples:
      | codigo     | estado    | mensaje                                  |
      | ENV-204518 | En camino | Solo se puede anular un envío registrado |
      | ENV-198342 | Entregado | Solo se puede anular un envío registrado |
      | ENV-201877 | Anulado   | El envío ya está anulado                 |
