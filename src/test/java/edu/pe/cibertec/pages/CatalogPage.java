package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class CatalogPage {

    private AppiumDriver driver;

    // Locators (ajusta si el id cambia)
    private By searchInput = By.id("search_input");
    private By categoryFilter = By.id("spinner_category");
    private By electronicsOption = By.xpath("//android.widget.TextView[@text='Electrónica']");
    private By productList = By.id("product_list");

    public CatalogPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public void searchProduct(String product) {
        driver.findElement(searchInput).sendKeys(product);
    }

    public void filterByCategory() {
        driver.findElement(categoryFilter).click();
        driver.findElement(electronicsOption).click();
    }

    public boolean isProductListVisible() {
        return driver.findElement(productList).isDisplayed();
    }
}
