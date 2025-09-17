package utils;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.openqa.selenium.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ReportManager {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();
    private static final String REPORT_DIR = "reports";
    private static final String SCREENSHOT_DIR = REPORT_DIR + "/screenshots";

    public static synchronized void initReports() {
        if (extent == null) {
            try {
                Files.createDirectories(Paths.get(REPORT_DIR));
                Files.createDirectories(Paths.get(SCREENSHOT_DIR));
            } catch (IOException e) {
                e.printStackTrace();
            }

            String reportPath = REPORT_DIR + "/ExtentReport.html";
            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setDocumentTitle("SauceDemo Automation Report");
            spark.config().setReportName("SauceDemo Test Results");
            spark.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("User", System.getProperty("user.name"));
        }
    }

    public static synchronized void flushReports() {
        if (extent != null) {
            extent.flush();
            extent = null;
        }
    }

    public static ExtentTest startTest(String testName, String description) {
        if (extent == null) {
            initReports();
        }
        ExtentTest test = extent.createTest(testName, description);
        testThread.set(test);
        return test;
    }

    public static ExtentTest getTest() {
        return testThread.get();
    }

    public static void endTest() {
        testThread.remove();
    }

    public static String captureScreenshot(WebDriver driver, String screenshotName) {
        try {
            if (driver == null) return null;
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
            String fileName = screenshotName.replaceAll("[^a-zA-Z0-9-_\\.]", "_") + "_" + timestamp + ".png";
            Path dest = Paths.get(SCREENSHOT_DIR, fileName);
            Files.createDirectories(dest.getParent());

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
            return dest.toString().replace("\\", "/");
        } catch (IOException | WebDriverException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void pass(String message) {
        ExtentTest t = getTest();
        if (t != null) t.pass(message);
    }

    public static void info(String message) {
        ExtentTest t = getTest();
        if (t != null) t.info(message);
    }

    public static void fail(String message) {
        ExtentTest t = getTest();
        if (t != null) t.fail(message);
    }

    public static void failWithScreen(WebDriver driver, String message, String screenshotName) {
        ExtentTest t = getTest();
        if (t != null) {
            String path = captureScreenshot(driver, screenshotName);
            if (path != null) {
                t.fail(message, MediaEntityBuilder.createScreenCaptureFromPath(path).build());
            } else {
                t.fail(message);
            }
        }
    }

            
        
    }

