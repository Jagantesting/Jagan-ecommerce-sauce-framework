package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.LogManager;

public class CheckoutCompletePage {

    private WebDriver driver;

    private final By successMessage = By.className("complete-header");

    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
    }

    public String getSuccessMessage() {
        String msg = driver.findElement(successMessage).getText();
        LogManager.info("Order success message: " + msg);
        return msg;
    }
}
