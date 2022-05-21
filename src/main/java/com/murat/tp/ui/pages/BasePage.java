package com.murat.tp.ui.pages;

import com.murat.tp.config.AutomationConfig;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

@Slf4j
public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        int timeoutSeconds = AutomationConfig.create().explicitTimeoutSeconds();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        PageFactory.initElements(driver, this);
    }

    protected WebElement waitVisible(WebElement element) {
        log.debug("Wait for element to be visible: {}", element);
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected WebElement waitClickable(WebElement element) {
        log.debug("Wait for element to be clickable: {}", element);
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    protected List<WebElement> waitAllVisible(List<WebElement> elements) {
        log.debug("Wait for all elements to be visible");
        return wait.until(ExpectedConditions.visibilityOfAllElements(elements));
    }

    protected void click(WebElement element) {
        WebElement target = waitClickable(element);
        log.info("Click element {}", target);
        scrollIntoView(target);
        target.click();
    }

    protected void type(WebElement element, String text) {
        WebElement target = waitVisible(element);
        log.info("Type '{}' into {}", text, target);
        target.clear();
        target.sendKeys(text);
    }

    protected String getText(WebElement element) {
        WebElement target = waitVisible(element);
        String text = target.getText().trim();
        log.info("Read text '{}' from {}", text, target);
        return text;
    }

    protected boolean isDisplayed(WebElement element) {
        try {
            boolean displayed = waitVisible(element).isDisplayed();
            log.info("Element displayed={}: {}", displayed, element);
            return displayed;
        } catch (TimeoutException | NoSuchElementException e) {
            log.warn("Element not displayed within timeout: {}", element);
            return false;
        }
    }

    protected void scrollIntoView(WebElement element) {
        log.debug("Scroll element into view: {}", element);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }
}
