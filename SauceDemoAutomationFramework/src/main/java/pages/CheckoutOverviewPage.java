package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.LogManager;

public class CheckoutOverviewPage {

    private WebDriver driver;

    private final By finishButton = By.id("finish");

    public CheckoutOverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    public CheckoutCompletePage clickFinish() {
        driver.findElement(finishButton).click();
        LogManager.info("Clicked Finish button");
        return new CheckoutCompletePage(driver);
    }
}
