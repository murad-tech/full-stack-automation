package com.murat.tp.ui.pages;

import com.murat.tp.ui.components.Header;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class ProductsPage extends BasePage {
    @FindBy(css = ".features_items h2.title")
    private WebElement sectionHeading;

    @FindBy(id = "search_product")
    private WebElement searchInput;

    @FindBy(id = "submit_search")
    private WebElement searchButton;

    @FindBy(css = ".features_items .productinfo.text-center p")
    private List<WebElement> productNames;

    @FindBy(css = ".features_items .choose a[href*='/product_details/']")
    private List<WebElement> viewProductLinks;

    private final Header header;

    public ProductsPage(WebDriver driver) {
        super(driver);
        this.header = new Header(driver);
    }

    public Header header() {
        return header;
    }

    @Step("Verify products page is loaded")
    public boolean isLoaded() {
        return isDisplayed(sectionHeading) && isDisplayed(searchInput);
    }

    @Step("Get products section heading")
    public String getHeadingText() {
        return getText(sectionHeading);
    }

    @Step("Search products for: {query}")
    public ProductsPage searchFor(String query) {
        type(searchInput, query);
        click(searchButton);
        return this;
    }

    @Step("Get visible product names")
    public List<String> getProductNames() {
        return waitAllVisible(productNames).stream()
                .map(el -> el.getText().trim())
                .toList();
    }

    @Step("Open details for product at index {index}")
    public ProductDetailsPage openProductDetails(int index) {
        List<WebElement> links = waitAllVisible(viewProductLinks);
        click(links.get(index));
        return new ProductDetailsPage(driver);
    }
}
