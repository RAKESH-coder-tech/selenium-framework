package tests;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utils.ExtentReportManager;
import utils.ScreenshotUtil;
import utils.DriverManager;
import com.aventstack.extentreports.Status;

public class BaseTest {
    protected WebDriver driver;

    @BeforeSuite
    public void setUpSuite() {
        ExtentReportManager.initReport();
    }

    @BeforeMethod
    public void setUp(ITestResult result) {
        driver = DriverManager.getDriver();
        ExtentReportManager.createTest(result.getMethod().getMethodName());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getMethod().getMethodName());
            ExtentReportManager.getTest().fail("Test Failed: " + result.getThrowable());
            ExtentReportManager.getTest().addScreenCaptureFromPath(screenshotPath);
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            ExtentReportManager.getTest().pass("Test Passed");
        } else if (result.getStatus() == ITestResult.SKIP) {
            ExtentReportManager.getTest().skip("Test Skipped: " + result.getThrowable());
        }

        DriverManager.quitDriver();
    }

    @AfterSuite
    public void tearDownSuite() {
        ExtentReportManager.flushReport();
    }

    protected void logStep(String stepDescription) {
        ExtentReportManager.getTest().log(Status.INFO, stepDescription);
    }

    protected void logPass(String message) {
        ExtentReportManager.getTest().log(Status.PASS, message);
    }

    protected void logFail(String message) {
        ExtentReportManager.getTest().log(Status.FAIL, message);
    }
}