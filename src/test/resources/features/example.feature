Feature: Verificación de página web

  Scenario: Verificar el título de Example.com
    Given que navego a la página "https://www.example.com"
    Then el título de la página debería ser "Example Domain"
