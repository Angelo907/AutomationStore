package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Header;

public class HeaderSteps {

    private final Header header;

    public HeaderSteps(World world) {
        header = new Header(world.driver);

    }

    @When("Doy click en la opción iniciar sesión")
    public void hacerClickIniciarSesion() {
        header.hacerClickInicioSesion();
    }

    @Then("Debería visualizar mi usuario logeado en la pantalla")
    public void verificarUsuarioLogeado() {
        header.verifyPage();
    }

    @Given("Ingreso a la categoria Accesorios y selecciono la subcategoria Home Accesories")
    public void ingresarCategoria() {
        header.hacerClickCategoria();
    }

    @And("Debo visualizar el carrito de compras deshabilitado")
    public void visualizarCarritoDeshabilitado() {
        header.validarCarrito();
    }
}
