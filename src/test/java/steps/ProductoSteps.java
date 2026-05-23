package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import pages.ProductoPage;

public class ProductoSteps {
    private final ProductoPage productoPage;

    public ProductoSteps(World world) {
        productoPage = new ProductoPage(world.driver);
    }

    @And("Hago click en el boton de vista rapida del producto {string}")
    public void hacerClickVistaRapida(String producto) {
        productoPage.hacerClickVistaRapida(producto);
    }
}
