package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.ja.且つ;
import org.openqa.selenium.By;
import pages.VistaRapidaPage;

public class VistaRapidaSteps {

    private final VistaRapidaPage vistaRapida;

    public VistaRapidaSteps(World world) {
        vistaRapida = new VistaRapidaPage(world.driver);
    }

    @And("Debo visualizar la ventana de vista rapida del producto {string}")
    public void visualizarVentanaVistaRapida(String producto) {
        vistaRapida.validarVistaRapida(producto);
    }

    @When("Ingreso la cantidad {int} y hago click en el boton de anadir al carrito")
    public void agregarProductoCarrito(int cantidad) {
        vistaRapida.aumentarCantidadProducto(cantidad);
        vistaRapida.hacerClickAgregarProducto();
    }
}
