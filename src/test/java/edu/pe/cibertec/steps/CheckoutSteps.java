package edu.pe.cibertec.steps;

import edu.pe.cibertec.pages.CheckoutPage;
import edu.pe.cibertec.pages.ShippingPage;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import utils.DriverFactory;

public class CheckoutSteps {

    private AppiumDriver driver;
    private CheckoutPage checkoutPage;
    private ShippingPage shippingPage;

    @Before
    public void setUp() {
        driver = DriverFactory.getDriver();
        checkoutPage = new CheckoutPage(driver);
        shippingPage = new ShippingPage(driver);
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    @Given("que el usuario tiene el carrito vacio")
    public void carritoVacio() {}

    @When("intenta proceder al checkout")
    public void intentaCheckout() {
        checkoutPage.proceedCheckout();
    }

    @Then("deberia ver mensaje de carrito vacio")
    public void mensajeCarritoVacio() {
        Assertions.assertTrue(checkoutPage.isEmptyCartMessageVisible());
    }
}
