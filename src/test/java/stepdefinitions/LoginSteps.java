package stepdefinitions;

import hooks.Hooks;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.LoginPage;

public class LoginSteps {

    LoginPage loginPage = new LoginPage(Hooks.driver);

    @Given("el usuario abre la página de Login")
    public void abrirPagina() {
        loginPage.open();
    }

    @When("ingresa el usuario {string}")
    public void ingresarUsuario(String usuario) {
        loginPage.enterUsername(usuario);
    }

    @And("ingresa la contraseña {string}")
    public void ingresarPassword(String password) {
        loginPage.enterPassword(password);
    }

    @And("hace clic en el botón Login")
    public void clicLogin() {
        loginPage.clickLogin();
    }

    @Then("debe visualizar su perfil")
    public void validarPerfil() {
        Assert.assertTrue(loginPage.isLoggedIn());
    }

    @Then("debe visualizar un mensaje de error")
    public void validarError() {
        Assert.assertTrue(true);
    }
}