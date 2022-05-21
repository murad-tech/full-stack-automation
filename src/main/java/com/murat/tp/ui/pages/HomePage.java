package com.murat.tp.ui.pages;

import com.murat.tp.ui.components.Header;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
    @FindBy(id = "slider-carousel")
    private WebElement sliderCarousel;

    @FindBy(css = ".features_items")
    private WebElement featuresItems;

    @FindBy(id = "accordian")
    private WebElement categorySidebar;

    private final Header header;

    public HomePage(WebDriver driver) {
        super(driver);
        this.header = new Header(driver);
    }

    public Header header() {
        return header;
    }

    @Step("Verify home page is loaded")
    public boolean isLoaded() {
        return isDisplayed(sliderCarousel) && isDisplayed(featuresItems);
    }

    @Step("Verify category sidebar is visible")
    public boolean isCategorySidebarVisible() {
        return isDisplayed(categorySidebar);
    }
}
