package com.qa.automation.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.qa.automation.driver.DriverManager;
import com.qa.automation.reports.ExtentManager;
import com.qa.automation.utils.ScreenshotUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private static final Logger LOGGER = LoggerFactory.getLogger(TestListener.class);
    private static final ThreadLocal<ExtentTest> CURRENT_TEST = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        LOGGER.info("Starting suite: {}", context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentReports reports = ExtentManager.getInstance();
        ExtentTest test = reports.createTest(result.getMethod().getMethodName(), result.getMethod().getDescription());
        CURRENT_TEST.set(test);
        LOGGER.info("Starting test: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        ExtentTest test = CURRENT_TEST.get();
        if (DriverManager.hasDriver()) {
            String screenshotPath = ScreenshotUtils.captureScreenshot(DriverManager.getDriver(), testName);
            if (test != null && screenshotPath != null) {
                try {
                    test.pass("Test passed successfully",
                            MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
                } catch (Exception ex) {
                    test.pass("Test passed successfully");
                    LOGGER.warn("Could not attach screenshot to report", ex);
                }
            } else if (test != null) {
                test.pass("Test passed successfully");
            }
        } else if (test != null) {
            test.pass("Test passed successfully");
        }
        LOGGER.info("Test passed: {}", testName);
        CURRENT_TEST.remove();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        LOGGER.error("Test failed: {}", testName, result.getThrowable());
        ExtentTest test = CURRENT_TEST.get();
        if (DriverManager.hasDriver()) {
            String screenshotPath = ScreenshotUtils.captureScreenshot(DriverManager.getDriver(), testName);
            if (test != null && screenshotPath != null) {
                try {
                    test.fail(result.getThrowable(),
                            MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
                } catch (Exception ex) {
                    test.fail(result.getThrowable());
                    LOGGER.warn("Could not attach screenshot to report", ex);
                }
            } else if (test != null) {
                test.fail(result.getThrowable());
            }
        } else if (test != null) {
            test.fail(result.getThrowable());
        }
        CURRENT_TEST.remove();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = CURRENT_TEST.get();
        if (test != null) {
            test.skip(result.getThrowable());
        }
        LOGGER.warn("Test skipped: {}", result.getMethod().getMethodName());
        CURRENT_TEST.remove();
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.flush();
        LOGGER.info("Finished suite: {}", context.getName());
    }
}
