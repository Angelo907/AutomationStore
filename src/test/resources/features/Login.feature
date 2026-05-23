Feature: Inicio de sesión

  Background: Precondiciones
    Given Navego a la pagina Store y estoy en la página de la tienda

  Scenario Outline: Iniciar sesión con credenciales validas
    Given Doy click en la opción iniciar sesión
    When Ingreso el correo "<correo>" y contrasena "<contrasena>"
    Then Debería visualizar mi usuario logeado en la pantalla
    And Verifico que se muestre la pagina principal de productos "PRODUCTOS DESTACADOS"

    Examples:
      | correo           | contrasena |
      | angelo@gmail.com | Ang@xf1003 |