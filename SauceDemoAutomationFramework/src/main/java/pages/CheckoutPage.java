package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.LogManager;

public class CheckoutPage {

    private WebDriver driver;

    private final By firstNameField = By.id("first-name");
    private final By lastNameField  = By.id("last-name");
    private final By postalCodeField= By.id("postal-code");
    private final By continueButton = By.id("continue");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public CheckoutOverviewPage enterDetailsAndContinue(String first, String last, String zip) {
        driver.findElement(firstNameField).sendKeys(first);
        driver.findElement(lastNameField).sendKeys(last);
        driver.findElement(postalCodeField).sendKeys(zip);
        LogManager.info("Entered checkout details: " + first + " " + last + " " + zip);
        driver.findElement(continueButton).click();
        return new CheckoutOverviewPage(driver);
    }
}
