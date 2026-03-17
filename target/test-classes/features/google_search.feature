Feature: Búsqueda en Google

  Scenario: Buscar LinkedIn en Google
    Given que abro Google
    And busco "LinkedIn" en Google
    Then el título de la página debe contener "LinkedIn"
