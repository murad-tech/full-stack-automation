package com.murat.tp.base;

import com.murat.tp.config.AutomationConfig;
import com.murat.tp.ui.driver.DriverFactory;
import com.murat.tp.ui.driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseUiTest {
    protected WebDriver driver;
    protected AutomationConfig config;

    @BeforeMethod
    public void setUpDriver() {
        config = AutomationConfig.create();
        DriverManager.setDriver(DriverFactory.createDriver(config));
        driver = DriverManager.getDriver();
        driver.get(config.baseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDownDriver() {
        DriverManager.quitDriver();
    }
}
