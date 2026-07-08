Feature: Búsqueda de libros

  Scenario: Buscar libro existente
    Given el usuario abre Book Store
    When busca el libro "Git Pocket Guide"
    Then el libro debe aparecer en los resultados

  Scenario: Buscar libro inexistente
    Given el usuario abre Book Store
    When busca el libro "LibroInexistente123"
    Then no deben aparecer resultados