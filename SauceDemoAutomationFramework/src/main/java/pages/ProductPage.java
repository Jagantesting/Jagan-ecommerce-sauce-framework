package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.LogManager;
import utils.ReportManager;

public class ProductPage {

    private WebDriver driver;

    private final By addToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    private final By cartIcon = By.className("shopping_cart_link");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addBackpackToCart() {
        driver.findElement(addToCartButton).click();
        LogManager.info("Added Backpack to Cart");
        ReportManager.pass("Added Backpack to Cart");
    }

    public CartPage goToCart() {
        driver.findElement(cartIcon).click();
        LogManager.info("Navigated to Cart page");
        return new CartPage(driver);
    }
}
