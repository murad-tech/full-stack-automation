package com.murat.tp.ui.driver;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public final class BrowserOptions {
    private static final String AD_BLOCK_RULES = String.join(", ",
            "MAP *.googlesyndication.com 127.0.0.1",
            "MAP *.doubleclick.net 127.0.0.1",
            "MAP *.googleadservices.com 127.0.0.1",
            "MAP *.adservice.google.com 127.0.0.1",
            "MAP *.googletagservices.com 127.0.0.1",
            "MAP pagead2.googlesyndication.com 127.0.0.1"
    );

    private BrowserOptions() {
    }

    public static Capabilities forBrowser(String browser) {
        if (browser == null) {
            throw new IllegalArgumentException("Browser name must not be null");
        }
        return switch (browser.toLowerCase()) {
            case "chrome", "chromium" -> chromeOptions();
            case "firefox" -> new FirefoxOptions();
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
        };
    }

    private static ChromeOptions chromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments(
                "--disable-dev-shm-usage",
                "--no-sandbox",
                "--disable-notifications",
                "--disable-popup-blocking",
                "--host-resolver-rules=" + AD_BLOCK_RULES
        );
        return options;
    }
}
