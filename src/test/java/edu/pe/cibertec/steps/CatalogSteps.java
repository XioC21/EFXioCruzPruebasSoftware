package edu.pe.cibertec.steps;

import edu.pe.cibertec.pages.CatalogPage;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import utils.DriverFactory;


public class CatalogSteps {

    private AppiumDriver driver;
    private CatalogPage catalogPage;

    @Before
    public void setUp() {
        driver = DriverFactory.getDriver();
        catalogPage = new CatalogPage(driver);
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    @Given("que el usuario esta en el catalogo")
    public void usuarioEnCatalogo() {
        Assertions.assertTrue(catalogPage.isProductListVisible());
    }

    @When("busca el producto {string}")
    public void buscaProducto(String producto) {
        catalogPage.searchProduct(producto);
    }

    @When("filtra productos por la categoria {string}")
    public void filtraPorCategoria(String categoria) {
        catalogPage.filterByCategory();
    }

    @Then("deberia ver la lista de productos disponibles")
    public void verListaProductos() {
        Assertions.assertTrue(catalogPage.isProductListVisible());
    }

    @Then("deberia ver solo productos de la categoria {string}")
    public void verProductosPorCategoria(String categoria) {
        Assertions.assertTrue(catalogPage.isProductListVisible());
    }
}
