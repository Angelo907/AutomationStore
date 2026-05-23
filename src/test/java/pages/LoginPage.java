package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.BasePage;
import utilities.Logs;

public class LoginPage extends BasePage {

    private final By inputEmail = By.id("field-email");
    private final By inputPassword = By.id("field-password");
    private final By buttonIncioSesion = By.id("submit-login");
    private final By tilteProductos = By.xpath("//h2[normalize-space()='Productos Destacados']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void verifyPage() {

    }
    public void  ingresarCredenciales(String email, String password) {
        Logs.info("Ingresando credenciales del usuario");
        type(inputEmail,email);
        type(inputPassword,password);
        click(buttonIncioSesion);
    }
    public String verificarPaginaProductos(){
        Logs.info("Validando que se redirige a la pagina de productos");
        waitForVisibility(tilteProductos);
        return find(tilteProductos).getText();
    }
}
