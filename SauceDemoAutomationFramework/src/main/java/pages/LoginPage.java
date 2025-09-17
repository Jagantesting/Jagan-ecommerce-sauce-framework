package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.LogManager;
import utils.ReportManager;

public class LoginPage {

    private WebDriver driver;

    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton   = By.id("login-button");
    private final By errorMessage  = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
        LogManager.info("Entered username: " + username);
        ReportManager.info("Entered username");
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
        LogManager.info("Entered password");
        ReportManager.info("Entered password");
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
        LogManager.info("Clicked Login button");
        ReportManager.info("Clicked Login button");
    }

    public String getErrorMessage() {
        String msg = driver.findElement(errorMessage).getText();
        LogManager.info("Error message: " + msg);
        return msg;
    }

    public pages.ProductPage loginValidUser(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return new ProductPage(driver);
    }
}
