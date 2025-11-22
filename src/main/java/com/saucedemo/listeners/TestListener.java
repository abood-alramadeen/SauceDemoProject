package com.saucedemo.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.saucedemo.base.BaseTest;
import com.saucedemo.utils.ExtentReportManager;
import com.saucedemo.utils.ScreenshotUtil;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private static ExtentReports extent = ExtentReportManager.getInstance();

    @Override
    public void onStart(ITestContext context) {
        System.out.println("========================================");
        System.out.println("Test Suite Started: " + context.getName());
        System.out.println("========================================");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("========================================");
        System.out.println("Test Suite Finished: " + context.getName());
        System.out.println("========================================");
        extent.flush();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();

        ExtentTest test = extent.createTest(testName, description);
        ExtentReportManager.setTest(test);

        ExtentReportManager.info("Test Started: " + testName);
        System.out.println("▶ Starting Test: " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();

        ExtentReportManager.pass("✅ Test Passed: " + testName);
        System.out.println("✅ Test Passed: " + testName);

        ExtentReportManager.removeTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();

        ExtentReportManager.fail("❌ Test Failed: " + testName);
        ExtentReportManager.fail("Error: " + result.getThrowable().getMessage());

        System.out.println("❌ Test Failed: " + testName);
        System.out.println("Error: " + result.getThrowable().getMessage());

        // Capture Screenshot on Failure
        Object testClass = result.getInstance();
        if (testClass instanceof BaseTest) {
            BaseTest baseTest = (BaseTest) testClass;
            if (baseTest.driver != null) {
                String screenshotPath = ScreenshotUtil.captureScreenshot(
                        baseTest.driver,
                        testName + "_FAILED"
                );

                // Attach screenshot to report
                try {
                    String base64Screenshot = ScreenshotUtil.getScreenshotBase64(baseTest.driver);
                    ExtentReportManager.getTest().fail("Screenshot on Failure:",
                            MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
                } catch (Exception e) {
                    ExtentReportManager.fail("Failed to attach screenshot: " + e.getMessage());
                }
            }
        }

        ExtentReportManager.removeTest();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();

        ExtentReportManager.skip("⏭ Test Skipped: " + testName);
        ExtentReportManager.skip("Reason: " + result.getThrowable().getMessage());

        System.out.println("⏭ Test Skipped: " + testName);

        ExtentReportManager.removeTest();
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // Not used
    }
}