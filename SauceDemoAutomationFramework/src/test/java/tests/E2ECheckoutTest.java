package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.ReportManager;

public class E2ECheckoutTest extends BaseTest {

    @Test(description = "Verify complete checkout flow")
    public void testEndToEndCheckout() {
        ReportManager.startTest("E2ECheckoutTest", "End-to-End Shopping Flow");

        // Login
        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = loginPage.loginValidUser("standard_user", "secret_sauce");

        // Add product
        productPage.addBackpackToCart();

        // Cart → Checkout
        CartPage cartPage = productPage.goToCart();
        CheckoutPage checkoutPage = cartPage.clickCheckout();

        // Enter details
        CheckoutOverviewPage overviewPage = checkoutPage.enterDetailsAndContinue("John", "Doe", "12345");

        // Finish order
        CheckoutCompletePage completePage = overviewPage.clickFinish();
        String successMsg = completePage.getSuccessMessage();

        Assert.assertTrue(successMsg.toLowerCase().contains("thank"), "Order not completed!");
        ReportManager.pass("Order placed successfully → " + successMsg);
    }
}
