package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.BasePage;
import utilities.Logs;

public class VistaRapidaPage extends BasePage {

    private final String titleProducto = "//div[contains(@class,'modal-content')][.//h1[text()='%s']]";
    private final By buttonAumentar = By.className("bootstrap-touchspin-up");
    private final By buttonDisminuir = By.className("bootstrap-touchspin-down");
    private final By buttonAregar = By.xpath("//button[@data-button-action='add-to-cart']");
    public VistaRapidaPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void verifyPage() {

    }
    public void validarVistaRapida(String producto) {
        Logs.info("Validando que se muestra la vista rapida del producto: " + producto);
        final var titleVistaRapida = getLocatorByXPath(String.format(titleProducto, producto));
        isDisplayed(titleVistaRapida);
        isEnabled(titleVistaRapida);

    }
    public void aumentarCantidadProducto(int cantidad){
        Logs.info("Aumentando cantidad de producto, cantidad: " + cantidad);
        for (int i = 1; i < cantidad; i++) {
            waitForVisibility(buttonAumentar);
            waitForClickable(buttonAumentar);
            click(buttonAumentar);
        }
    }
    public void hacerClickAgregarProducto(){
        Logs.info("Agregando producto al carrito");
        waitForVisibility(buttonAregar);
        waitForClickable(buttonAregar);
        click(buttonAregar);

    }
}
