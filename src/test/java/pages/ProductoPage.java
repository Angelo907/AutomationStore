package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.BasePage;
import utilities.Logs;

public class ProductoPage extends BasePage {

    private final String productoCard =
            "//article[contains(@class,'product-miniature')][.//a[text()='%s']]";

    private final String quickViewButton =
            productoCard + "//a[contains(@class,'quick-view')]";

    public ProductoPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void verifyPage() {

    }
    private By getProductoCard(String producto) {
        return By.xpath(String.format(productoCard, producto));
    }

    private By getVistaRapida(String producto) {
        return By.xpath(String.format(quickViewButton, producto));
    }

    public void hacerClickVistaRapida(String nombreProducto) {
        Logs.info("Haciendo click en vista rápida del producto: " + nombreProducto);
        final var producto = getProductoCard(nombreProducto);
        final var vistaRapida = getVistaRapida(nombreProducto);
        hover(producto);
        waitForVisibility(vistaRapida);
        click(vistaRapida);
    }
}
