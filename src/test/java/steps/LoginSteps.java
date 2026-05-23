package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;

public class LoginSteps {
    private final LoginPage loginPage;

    public LoginSteps(World world) {
        loginPage = new LoginPage(world.driver);
    }

    @When("Ingreso el correo {string} y contrasena {string}")
    public void ingresarCredenciales(String email, String password) {
        loginPage.ingresarCredenciales(email, password);
    }

}
