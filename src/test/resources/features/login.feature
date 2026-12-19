@login
Feature: Inicio de sesión

  Scenario: Ingreso exitoso
    Given que Ana está en la pantalla de login
    When ingresa usuario "ana" y contraseña "Cibertec123"
    Then debería ver el saludo "Hola, Ana Flores"

  Scenario Outline: Validaciones de login
    Given que Ana está en la pantalla de login
    When ingresa usuario "<usuario>" y contraseña "<clave>"
    Then debería ver el mensaje "<mensaje>"
    And debería permanecer en la pantalla de login

    Examples:
      | usuario | clave       | mensaje                      |
      |         | Cibertec123 | El usuario es obligatorio    |
      | ana     |             | La contraseña es obligatoria |
      | ana     | wrongpass   | Credenciales inválidas       |