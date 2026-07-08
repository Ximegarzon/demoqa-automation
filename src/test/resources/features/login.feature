Feature: Login en DemoQA Book Store

  Scenario: Login exitoso
    Given el usuario abre la página de Login
    When ingresa el usuario "ximenaqa2026"
    And ingresa la contraseña "Qa12345*"
    And hace clic en el botón Login
    Then debe visualizar su perfil

  Scenario: Login fallido
    Given el usuario abre la página de Login
    When ingresa el usuario "usuarioInvalido"
    And ingresa la contraseña "Password123*"
    And hace clic en el botón Login
    Then debe visualizar un mensaje de error