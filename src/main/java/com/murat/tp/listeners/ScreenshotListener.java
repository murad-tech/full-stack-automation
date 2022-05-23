package com.murat.tp.listeners;

import com.murat.tp.ui.driver.DriverManager;
import io.qameta.allure.Attachment;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

@Slf4j
public class ScreenshotListener implements ITestListener, IInvokedMethodListener {
    private static final String SCREENSHOT_ATTACHED = "screenshotAttached";

    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod() && !testResult.isSuccess()) {
            captureIfNeeded(testResult);
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        captureIfNeeded(result);
    }

    private void captureIfNeeded(ITestResult result) {
        if (Boolean.TRUE.equals(result.getAttribute(SCREENSHOT_ATTACHED))) {
            return;
        }
        WebDriver driver = DriverManager.getDriver();
        if (!(driver instanceof TakesScreenshot screenshotDriver)) {
            return;
        }
        String testName = result.getMethod() != null
                ? result.getMethod().getMethodName()
                : result.getName();
        try {
            log.info("Capturing failure screenshot for test: {}", testName);
            attachScreenshot(testName, screenshotDriver.getScreenshotAs(OutputType.BYTES));
            result.setAttribute(SCREENSHOT_ATTACHED, Boolean.TRUE);
        } catch (Exception e) {
            log.warn("Failed to capture screenshot for test: {}", testName, e);
        }
    }

    @Attachment(value = "Failure screenshot: {testName}", type = "image/png")
    public byte[] attachScreenshot(String testName, byte[] screenshot) {
        return screenshot;
    }
}
