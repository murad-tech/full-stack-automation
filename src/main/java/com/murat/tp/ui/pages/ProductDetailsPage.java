package com.murat.tp.ui.pages;

import com.murat.tp.ui.components.Header;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductDetailsPage extends BasePage {
    @FindBy(css = ".product-information")
    private WebElement productInfoSection;

    @FindBy(css = ".product-information h2")
    private WebElement productName;

    @FindBy(xpath = "//div[@class='product-information']/p[contains(., 'Category:')]")
    private WebElement categoryText;

    @FindBy(css = ".product-information span span")
    private WebElement priceText;

    @FindBy(xpath = "//div[@class='product-information']/p[b[contains(., 'Availability:')]]")
    private WebElement availabilityText;

    @FindBy(xpath = "//div[@class='product-information']/p[b[contains(., 'Condition:')]]")
    private WebElement conditionText;

    @FindBy(xpath = "//div[@class='product-information']/p[b[contains(., 'Brand:')]]")
    private WebElement brandText;

    @FindBy(id = "quantity")
    private WebElement quantityInput;

    @FindBy(css = ".product-information button.cart")
    private WebElement addToCartButton;

    @FindBy(css = "#cartModal a[href='/view_cart']")
    private WebElement viewCartModalLink;

    private final Header header;

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
        this.header = new Header(driver);
    }

    public Header header() {
        return header;
    }

    @Step("Verify product details page is loaded")
    public boolean isLoaded() {
        return isDisplayed(productInfoSection) && isDisplayed(productName);
    }

    @Step("Get product name from details page")
    public String getProductName() {
        return getText(productName);
    }

    @Step("Get product category from details page")
    public String getCategory() {
        return getText(categoryText);
    }

    @Step("Get product price from details page")
    public String getPrice() {
        return getText(priceText);
    }

    @Step("Verify availability, condition, and brand are displayed")
    public boolean hasMetadataVisible() {
        return isDisplayed(availabilityText)
                && isDisplayed(conditionText)
                && isDisplayed(brandText);
    }

    @Step("Set product quantity to {quantity}")
    public ProductDetailsPage setQuantity(int quantity) {
        type(quantityInput, String.valueOf(quantity));
        return this;
    }

    @Step("Add product to cart")
    public ProductDetailsPage addToCart() {
        click(addToCartButton);
        return this;
    }

    @Step("Open cart from confirmation modal")
    public CartPage viewCartFromModal() {
        click(viewCartModalLink);
        return new CartPage(driver);
    }
}
