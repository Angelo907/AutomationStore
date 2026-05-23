package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utilities.BasePage;
import utilities.Logs;

public class RegistroPage extends BasePage {

    private final By crearCuenta = By.xpath("//a[@data-link-action='display-register-form']");
    private final By radioBtnGenero= By.xpath("//input[@name='id_gender' and @value='1']");
    private final By inputNombre = By.id("field-firstname");
    private final By inputApellido = By.id("field-lastname");
    private final By inputCorreo = By.id("field-email");
    private final By inputContrasena = By.id("field-password");
    private final By inputFechaNacimiento = By.id("field-birthday");
    private final By checkboxes = By.xpath("//input[@type='checkbox']");
    private final By buttonGuardar = By.xpath("//button[@type='submit']");

    public RegistroPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public void verifyPage() {

    }
    public void clickCrearCuenta() {
        Logs.info("Haciendo click en Crear Cuenta");
        click(crearCuenta);
    }


    public void completarFormulario(String nombre, String apellido, String email, String contrasena, String fechaNacimiento) {
        Logs.info("Completando el Formulario");

        Logs.info("Dando click en tratamiento Sr o Sra ");
        click(radioBtnGenero);

        Logs.info("Escribiendo el nombre del usuario");
        type(inputNombre, nombre);

        Logs.info("Escribiendo el apellido del usuario");
        type(inputApellido,apellido);

        Logs.info("Escribiendo el email del usuario");
        type(inputCorreo,email);

        Logs.info("Escribiendo la contrasena del usuario");
        type(inputContrasena, contrasena);

        Logs.info("Escribiendo la fecha de nacimiento del usuario");
        type(inputFechaNacimiento,fechaNacimiento);

        Logs.info("Haciendo click en terminos y condiciones - Privacidad");
        //findAll(checkboxes).forEach(WebElement::click);
        click(checkboxes);
    }

    public void clickGuardarRegistro() {
        Logs.info("Haciendo click en el boton de guardar Registro");
        click(buttonGuardar);
    }




}
