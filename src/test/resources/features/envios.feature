@envios
Feature: Registro de envíos

  Background:
    Given que Ana ingresó a CiberEnvíos

  Scenario: Registrar un envío a domicilio y rastrearlo con su código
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
    And el detalle debería mostrar el código de la constancia
    And debería ver el mapa de la ruta
