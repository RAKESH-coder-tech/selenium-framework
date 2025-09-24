package utils;

import org.testng.ITestListener;
import org.testng.ITestResult;
import java.util.logging.Logger;
import java.util.logging.Level;

public class TestListener implements ITestListener {
    private static final Logger logger = Logger.getLogger(TestListener.class.getName());

    @Override
    public void onTestStart(ITestResult result) {
        logger.info("TEST STARTED: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("TEST PASSED: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        logger.log(Level.SEVERE, "TEST FAILED: " + result.getMethod().getMethodName());
        logger.log(Level.SEVERE, "FAILURE REASON: " + result.getThrowable().getMessage());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warning("TEST SKIPPED: " + result.getMethod().getMethodName());
    }
}