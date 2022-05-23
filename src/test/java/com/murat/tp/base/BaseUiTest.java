package com.murat.tp.base;

import com.murat.tp.config.AutomationConfig;
import com.murat.tp.listeners.ScreenshotListener;
import com.murat.tp.ui.driver.DriverFactory;
import com.murat.tp.ui.driver.DriverManager;
import com.murat.tp.ui.pages.HomePage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

@Listeners(ScreenshotListener.class)
public abstract class BaseUiTest {
    protected WebDriver driver;
    protected AutomationConfig config;
    protected HomePage homePage;

    @BeforeMethod
    public void setUpDriver() {
        config = AutomationConfig.create();
        DriverManager.setDriver(DriverFactory.createDriver(config));
        driver = DriverManager.getDriver();
        driver.get(config.baseUrl());
        homePage = new HomePage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDownDriver() {
        DriverManager.quitDriver();
    }
}
