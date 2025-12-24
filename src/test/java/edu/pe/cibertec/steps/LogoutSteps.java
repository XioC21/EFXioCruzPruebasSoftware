package edu.pe.cibertec.steps;

import edu.pe.cibertec.pages.ProfilePage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class LogoutSteps {

    private ProfilePage profilePage;

    @When("hace clic en cerrar sesion")
    public void cerrarSesion() {
        profilePage.clickLogout();
    }

    @Then("deberia regresar a la pantalla de login")
    public void regresarLogin() {
        Assertions.assertTrue(profilePage.isLogoutButtonVisible());
    }
}
