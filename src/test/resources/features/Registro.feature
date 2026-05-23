Feature: Product - Store

  Background: Precondiciones
    Given Navego a la pagina Store y estoy en la página de la tienda


Scenario Outline: Realizar el login - Store
  When Doy click en la opción iniciar sesión
  And Doy click en el link text cree una cuenta aquí
  And Lleno los campos del formulario para el registro con el nombre "<nombre>", el apellido "<apellido>", correo "<email>", password "<contrasena>" y fechaNacimiento "<nacimiento>"
  And Doy click en el botón guardar
  Then Debería visualizar mi usuario logeado en la pantalla

  Examples:
    | nombre | apellido | email            | contrasena | nacimiento |
    | Angelo | Santana  | angell@gmail.com | Ang@xf1003 | 10/03/2003 |


