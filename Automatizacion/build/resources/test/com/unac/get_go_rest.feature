Feature: automatizacion de rest api - pom
  yo como estudiante de calidad de software necesito
  construir una peticion a una api para aprender a
  automatizar servicios

  Scenario: consultar un usuario con metodo get
    Given dado que se establece la url base "https://gorest.co.in/"
    When se consulta un endpoint especifico "public/v2/users/" por id "6920261"
    Then se valida que el status code 200 y que la respuesta contenga el nombre "Jagadisha Asan"
