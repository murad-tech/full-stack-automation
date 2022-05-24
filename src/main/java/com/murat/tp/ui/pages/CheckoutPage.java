package com.murat.tp.ui.pages;

import com.murat.tp.ui.components.Header;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {
    @FindBy(id = "address_delivery")
    private WebElement deliveryAddressBox;

    @FindBy(id = "address_invoice")
    private WebElement billingAddressBox;

    @FindBy(id = "cart_info")
    private WebElement reviewOrderTable;

    @FindBy(css = "textarea[name='message']")
    private WebElement commentTextArea;

    @FindBy(css = "a[href='/payment']")
    private WebElement placeOrderButton;

    private final Header header;

    public CheckoutPage(WebDriver driver) {
        super(driver);
        this.header = new Header(driver);
    }

    public Header header() {
        return header;
    }

    @Step("Verify checkout page is loaded")
    public boolean isLoaded() {
        return isDisplayed(deliveryAddressBox) && isDisplayed(reviewOrderTable);
    }

    @Step("Get delivery address text")
    public String getDeliveryAddressText() {
        return getText(deliveryAddressBox);
    }

    @Step("Get billing address text")
    public String getBillingAddressText() {
        return getText(billingAddressBox);
    }

    @Step("Enter order comment: {comment}")
    public CheckoutPage enterComment(String comment) {
        type(commentTextArea, comment);
        return this;
    }

    @Step("Click Place Order")
    public PaymentPage placeOrder() {
        click(placeOrderButton);
        return new PaymentPage(driver);
    }
}
