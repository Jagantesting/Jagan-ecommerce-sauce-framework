package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ExcelUtils;
import utils.ReportManager;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return ExcelUtils.getTestData("Login");
    }

    @Test(dataProvider = "loginData", description = "Verify login functionality with multiple credentials")
    public void loginTest(String username, String password, String expectedResult) {
        ReportManager.startTest("LoginTest", "Testing login with user: " + username);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

        if (expectedResult.equalsIgnoreCase("success")) {
            String currentUrl = driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("inventory.html"), "Login failed for valid user");
            ReportManager.pass("Login successful → redirected to Inventory page");
        } else {
            String error = loginPage.getErrorMessage();
            Assert.assertTrue(error.toLowerCase().contains("epic"), "Error message not displayed");
            ReportManager.pass("Invalid login showed correct error message");
        }
    }
}
