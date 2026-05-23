Feature: Productos

  Background: precondiciones
    Given Navego a la pagina Store y estoy en la página de la tienda
    And Doy click en la opción iniciar sesión
    And Ingreso el correo "angelo@gmail.com" y contrasena "Ang@xf1003"
    And Debería visualizar mi usuario logeado en la pantalla
    And Verifico que se muestre la pagina principal de productos "PRODUCTOS DESTACADOS"


    Scenario Outline: Agregar productos al carrito de compras desde la vista rapida
      Given Ingreso a la categoria Accesorios y selecciono la subcategoria Home Accesories
      And Debo visualizar el carrito de compras deshabilitado
      And Hago click en el boton de vista rapida del producto "<producto>"
      And Debo visualizar la ventana de vista rapida del producto "<producto>"
      When Ingreso la cantidad <cantidad> y hago click en el boton de anadir al carrito
      Then Verifico que se muestre la ventana emergete de producto anadido indicando "<mensaje>"
      And Verifico que muestre la cantidad seleccionada <cantidad> y el nombre del producto "<producto>"
      And Verifico que el boton finalizar compra este habilitado y redirige a la pagina del carrito
      And Verifico que muestre la cantidad seleccionada <cantidad> y el nombre del producto "<producto>"
      And Verifico que la opcion del carrito este habilitado

      Examples:
        | producto                    | cantidad | mensaje                                               |
        | Mug The best is yet to come | 2        | Producto añadido correctamente a su carrito de compra |