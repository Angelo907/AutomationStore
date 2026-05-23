package pages;

import io.cucumber.java.bs.A;
import org.apache.logging.log4j.core.util.Assert;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.BasePage;
import utilities.Logs;

public class CatalogoPage extends BasePage {

    private final By tilteProductos = By.xpath("//h2[normalize-space()='Productos Destacados']");

    public CatalogoPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void verifyPage() {
        validateElement(tilteProductos);
    }

    public String verificarPaginaProductos(){
        Logs.info("Validando que se redirige al catalogo de productos destacados");
        waitForVisibility(tilteProductos);
        return find(tilteProductos).getText();
    }
}
