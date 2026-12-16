@login
Feature: Inicio de sesión en CiberEnvíos

  Background:
    Given que Ana abre CiberEnvíos

  Scenario: Ingreso exitoso
    When ingresa con el usuario "ana" y la contraseña "Cibertec123"
    Then debería ver el saludo "Hola, Ana Flores"

  Scenario Outline: Validación de credenciales
    When intenta ingresar con el usuario "<usuario>" y la contraseña "<clave>"
    Then debería ver el mensaje de error de login "<mensaje>"
    And debería permanecer en el login

    Examples:
      | usuario | clave       | mensaje                      |
      |         | Cibertec123 | El usuario es obligatorio    |
      | ana     |             | La contraseña es obligatoria |
      | ana     | incorrecta  | Credenciales inválidas       |
