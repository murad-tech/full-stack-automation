package com.murat.tp.ui.driver;

import com.murat.tp.config.AutomationConfig;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

@Slf4j
public final class DriverFactory {
    private DriverFactory() {
    }

    public static WebDriver createDriver() {
        return createDriver(AutomationConfig.create());
    }

    public static WebDriver createDriver(AutomationConfig config) {
        log.info("Starting remote {} session at {}", config.browser(), config.remoteUrl());
        Capabilities options = createOptions(config.browser());
        WebDriver driver = new RemoteWebDriver(toUrl(config.remoteUrl()), options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(config.pageLoadTimeoutSeconds()));
        if (config.implicitTimeoutSeconds() > 0) {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(config.implicitTimeoutSeconds()));
        }
        driver.manage().window().maximize();
        return driver;
    }

    static Capabilities createOptions(String browser) {
        if (browser == null) {
            throw new IllegalArgumentException("Browser name must not be null");
        }
        return switch (browser.toLowerCase()) {
            case "chrome", "chromium" -> {
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--disable-dev-shm-usage", "--no-sandbox");
                yield options;
            }
            case "firefox" -> new FirefoxOptions();
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
        };
    }

    private static URL toUrl(String remoteUrl) {
        try {
            return new URL(remoteUrl);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid remote WebDriver URL: " + remoteUrl, e);
        }
    }
}
