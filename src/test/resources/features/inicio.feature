Feature: Abrir CiberEnvíos

  @inicio
  Scenario: La app abre en el login
    Given que Ana abre CiberEnvíos
    Then debería ver el título "Ingresa a tu cuenta"
