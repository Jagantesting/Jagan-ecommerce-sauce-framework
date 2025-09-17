package base;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utils.DriverFactory;
import utils.ReportManager;
import utils.LogManager;

public class BaseTest {

    protected WebDriver driver;

    @Parameters({"browser"})
    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        ReportManager.initReports();
        LogManager.info("Starting test suite");
    }

    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser) {
        LogManager.info("Starting test on browser: " + browser);
        driver = DriverFactory.initDriver(browser);
        driver.get(utils.ConfigReader.getProperty("url"));
        ReportManager.startTest(this.getClass().getSimpleName(), "Tests from " + this.getClass().getSimpleName());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            LogManager.error("Test failed: " + result.getName(), result.getThrowable());
            ReportManager.failWithScreen(driver, "Test failed: " + result.getName(), result.getName());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            ReportManager.pass("Test passed: " + result.getName());
        }
        if (driver != null) {
            DriverFactory.quitDriver();
            LogManager.info("Browser closed successfully.");
        }
        ReportManager.endTest();
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        LogManager.info("Test suite finished");
        ReportManager.flushReports();
    }
}
