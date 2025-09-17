package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.LogManager;

public class CartPage {

    private WebDriver driver;

    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public CheckoutPage clickCheckout() {
        driver.findElement(checkoutButton).click();
        LogManager.info("Clicked Checkout button");
        return new CheckoutPage(driver);
    }
}
