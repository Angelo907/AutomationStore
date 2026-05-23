package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.BasePage;
import utilities.Logs;

public class Header extends BasePage {
    private final By inicioSesion = By.xpath("//span[text()='Iniciar sesión']");
    private final By usuarioLogeado = By.xpath("//a//span[@class='hidden-sm-down']");
    private final By categoriaAccesorio = By.xpath("//li[@id='category-6']//a[@class='dropdown-item']");
    private final By subCategoriaAccesorio = By.xpath("//li[@id='category-8']//a[@class='dropdown-item dropdown-submenu']");
    private final By buttonCarrito = By.className("blockcart");

    public Header(WebDriver driver) {
        super(driver);
    }

    @Override
    public void verifyPage() {
        Logs.info("Validando usuario logeado");
        waitForVisibility(usuarioLogeado);
        Assertions.assertAll(
                () -> Assertions.assertTrue(find(usuarioLogeado).isDisplayed()),
                () -> Assertions.assertTrue(find(usuarioLogeado).isEnabled())
        );

    }

    public void hacerClickInicioSesion(){
        Logs.info("Haciendo click en inicio sesion");
        click(inicioSesion);

    }
    public void hacerClickCategoria(){
        Logs.info("Haciendo click en categoria accesorio");
        click(categoriaAccesorio);

        Logs.info("Haciendo click en sub category home accesorio");
        click(subCategoriaAccesorio);
    }
    public void validarCarrito(){
        Logs.info("Validando carrito");
        Assertions.assertAll(
                ()-> Assertions.assertTrue(isDisplayed(buttonCarrito)),
                ()-> Assertions.assertFalse(isEnabled(buttonCarrito))
        );
    }
}
