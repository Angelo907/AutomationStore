package steps;

import io.cucumber.java.en.And;
import org.junit.jupiter.api.Assertions;
import pages.CatalogoPage;

public class CatalogoSteps {

    private final CatalogoPage catalogoPage;

    public CatalogoSteps(World world) {
        catalogoPage = new CatalogoPage(world.driver);
    }

    @And("Verifico que se muestre la pagina principal de productos {string}")
    public void verificarPaginaProductos(String titulo) {
        catalogoPage.verifyPage();
        Assertions.assertEquals(titulo,catalogoPage.verificarPaginaProductos());

    }
}
