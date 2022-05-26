package com.murat.tp.unit;

import com.murat.tp.config.AutomationConfig;
import com.murat.tp.ui.driver.BrowserOptions;
import com.murat.tp.ui.driver.DriverFactory;
import com.murat.tp.ui.driver.DriverManager;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class DriverFactoryTest {
    @AfterMethod(alwaysRun = true)
    public void cleanupThreadLocal() {
        DriverManager.quitDriver();
    }

    @Test
    public void createDriverAppliesTimeoutsAndMaximizesWindow() {
        AutomationConfig config = mock(AutomationConfig.class);
        when(config.browser()).thenReturn("chrome");
        when(config.remoteUrl()).thenReturn("http://localhost:4444/wd/hub");
        when(config.pageLoadTimeoutSeconds()).thenReturn(30);
        when(config.implicitTimeoutSeconds()).thenReturn(0);

        WebDriver mockDriver = mock(WebDriver.class);
        WebDriver.Options options = mock(WebDriver.Options.class);
        WebDriver.Timeouts timeouts = mock(WebDriver.Timeouts.class);
        WebDriver.Window window = mock(WebDriver.Window.class);
        when(mockDriver.manage()).thenReturn(options);
        when(options.timeouts()).thenReturn(timeouts);
        when(options.window()).thenReturn(window);

        WebDriver created = DriverFactory.createDriver(config, (url, caps) -> mockDriver);

        assertThat(created).isSameAs(mockDriver);
        verify(timeouts).pageLoadTimeout(Duration.ofSeconds(30));
        verify(timeouts, never()).implicitlyWait(any());
        verify(window).maximize();
    }

    @Test
    public void createDriverAppliesImplicitWaitWhenPositive() {
        AutomationConfig config = mock(AutomationConfig.class);
        when(config.browser()).thenReturn("firefox");
        when(config.remoteUrl()).thenReturn("http://localhost:4444/wd/hub");
        when(config.pageLoadTimeoutSeconds()).thenReturn(20);
        when(config.implicitTimeoutSeconds()).thenReturn(5);

        WebDriver mockDriver = mock(WebDriver.class);
        WebDriver.Options options = mock(WebDriver.Options.class);
        WebDriver.Timeouts timeouts = mock(WebDriver.Timeouts.class);
        WebDriver.Window window = mock(WebDriver.Window.class);
        when(mockDriver.manage()).thenReturn(options);
        when(options.timeouts()).thenReturn(timeouts);
        when(options.window()).thenReturn(window);

        DriverFactory.createDriver(config, (url, caps) -> mockDriver);

        verify(timeouts).pageLoadTimeout(Duration.ofSeconds(20));
        verify(timeouts).implicitlyWait(Duration.ofSeconds(5));
        verify(window).maximize();
    }

    @Test
    public void createDriverRejectsMalformedRemoteUrl() {
        AutomationConfig config = mock(AutomationConfig.class);
        when(config.browser()).thenReturn("chrome");
        when(config.remoteUrl()).thenReturn("not-a-valid-url");

        assertThatThrownBy(() -> DriverFactory.createDriver(config, (url, caps) -> mock(WebDriver.class)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Invalid remote WebDriver URL");
    }

    @Test
    public void browserOptionsBuildsChromeAndFirefoxAndRejectsUnknown() {
        Capabilities chrome = BrowserOptions.forBrowser("chrome");
        assertThat(chrome).isInstanceOf(ChromeOptions.class);
        assertThat(chrome.asMap().toString()).contains("host-resolver-rules");

        Capabilities firefox = BrowserOptions.forBrowser("firefox");
        assertThat(firefox).isInstanceOf(FirefoxOptions.class);

        assertThatThrownBy(() -> BrowserOptions.forBrowser("safari"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Unsupported browser");

        assertThatThrownBy(() -> BrowserOptions.forBrowser(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not be null");
    }

    @Test
    public void driverManagerQuitsAndRemovesThreadLocalDriver() {
        WebDriver mockDriver = mock(WebDriver.class);
        DriverManager.setDriver(mockDriver);
        assertThat(DriverManager.getDriver()).isSameAs(mockDriver);

        DriverManager.quitDriver();

        verify(mockDriver, times(1)).quit();
        assertThat(DriverManager.getDriver()).isNull();
    }
}
