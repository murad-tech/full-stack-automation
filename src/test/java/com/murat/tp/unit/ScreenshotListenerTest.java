package com.murat.tp.unit;

import com.murat.tp.listeners.ScreenshotListener;
import com.murat.tp.ui.driver.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.testng.IInvokedMethod;
import org.testng.ITestNGMethod;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.withSettings;

public class ScreenshotListenerTest {
    @AfterMethod(alwaysRun = true)
    public void clearDriver() {
        DriverManager.quitDriver();
    }

    @Test
    public void onTestFailureCapturesScreenshotWhenDriverPresent() {
        WebDriver driver = mock(WebDriver.class, withSettings().extraInterfaces(TakesScreenshot.class));
        TakesScreenshot screenshotDriver = (TakesScreenshot) driver;
        when(screenshotDriver.getScreenshotAs(OutputType.BYTES)).thenReturn(new byte[]{1, 2, 3});
        DriverManager.setDriver(driver);

        ITestResult result = mock(ITestResult.class);
        ITestNGMethod method = mock(ITestNGMethod.class);
        when(result.getMethod()).thenReturn(method);
        when(method.getMethodName()).thenReturn("sampleUiTest");

        ScreenshotListener listener = new ScreenshotListener();
        listener.onTestFailure(result);

        verify(screenshotDriver, times(1)).getScreenshotAs(OutputType.BYTES);
        verify(result).setAttribute("screenshotAttached", Boolean.TRUE);
    }

    @Test
    public void afterInvocationDoesNotCaptureTwiceWhenAlreadyAttached() {
        WebDriver driver = mock(WebDriver.class, withSettings().extraInterfaces(TakesScreenshot.class));
        TakesScreenshot screenshotDriver = (TakesScreenshot) driver;
        DriverManager.setDriver(driver);

        IInvokedMethod invokedMethod = mock(IInvokedMethod.class);
        when(invokedMethod.isTestMethod()).thenReturn(true);

        ITestResult result = mock(ITestResult.class);
        when(result.isSuccess()).thenReturn(false);
        when(result.getAttribute("screenshotAttached")).thenReturn(Boolean.TRUE);

        ScreenshotListener listener = new ScreenshotListener();
        listener.afterInvocation(invokedMethod, result);

        verify(screenshotDriver, never()).getScreenshotAs(OutputType.BYTES);
    }

    @Test
    public void onTestFailureSkipsCaptureWhenNoDriverInThreadLocal() {
        ITestResult result = mock(ITestResult.class);

        ScreenshotListener listener = new ScreenshotListener();
        listener.onTestFailure(result);

        verify(result, never()).setAttribute("screenshotAttached", Boolean.TRUE);
    }

    @Test
    public void onTestFailureSwallowsScreenshotException() {
        WebDriver driver = mock(WebDriver.class, withSettings().extraInterfaces(TakesScreenshot.class));
        TakesScreenshot screenshotDriver = (TakesScreenshot) driver;
        when(screenshotDriver.getScreenshotAs(OutputType.BYTES))
                .thenThrow(new WebDriverException("Browser disconnected"));
        DriverManager.setDriver(driver);

        ITestResult result = mock(ITestResult.class);
        when(result.getName()).thenReturn("disconnectedTest");

        ScreenshotListener listener = new ScreenshotListener();
        listener.onTestFailure(result);

        verify(screenshotDriver, times(1)).getScreenshotAs(OutputType.BYTES);
        verify(result, never()).setAttribute("screenshotAttached", Boolean.TRUE);
    }

    @Test
    public void afterInvocationSkipsPassingTestMethods() {
        IInvokedMethod invokedMethod = mock(IInvokedMethod.class);
        when(invokedMethod.isTestMethod()).thenReturn(true);

        ITestResult result = mock(ITestResult.class);
        when(result.isSuccess()).thenReturn(true);

        WebDriver driver = mock(WebDriver.class, withSettings().extraInterfaces(TakesScreenshot.class));
        DriverManager.setDriver(driver);

        ScreenshotListener listener = new ScreenshotListener();
        listener.afterInvocation(invokedMethod, result);

        verifyNoInteractions(driver);
    }
}
