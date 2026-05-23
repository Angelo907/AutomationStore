package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import pages.Header;
import pages.RegistroPage;

public class RegistroSteps {

    private final RegistroPage registroPage;

    public RegistroSteps(World world) {
        registroPage = new RegistroPage(world.driver);

    }

    @And("Doy click en el link text cree una cuenta aquí")
    public void hacerClickCrearCuenta() {
        registroPage.clickCrearCuenta();
    }

    @And("Lleno los campos del formulario para el registro con el nombre {string}, el apellido {string}, correo {string}, password {string} y fechaNacimiento {string}")
    public void completarFormulario(String nombre, String apellido, String email, String contrasena, String nacimiento) {
        registroPage.completarFormulario(nombre, apellido, email, contrasena, nacimiento);
    }

    @And("Doy click en el botón guardar")
    public void hacerClickBotonGuardar() {
        registroPage.clickGuardarRegistro();
    }
}
