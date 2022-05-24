package com.murat.tp.ui.pages;

import com.murat.tp.ui.components.Header;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PaymentPage extends BasePage {
    @FindBy(css = "input[data-qa='name-on-card']")
    private WebElement nameOnCardInput;

    @FindBy(css = "input[data-qa='card-number']")
    private WebElement cardNumberInput;

    @FindBy(css = "input[data-qa='cvc']")
    private WebElement cvcInput;

    @FindBy(css = "input[data-qa='expiry-month']")
    private WebElement expiryMonthInput;

    @FindBy(css = "input[data-qa='expiry-year']")
    private WebElement expiryYearInput;

    @FindBy(css = "button[data-qa='pay-button']")
    private WebElement payButton;

    @FindBy(css = "[data-qa='order-placed']")
    private WebElement orderPlacedHeading;

    @FindBy(xpath = "//h2[@data-qa='order-placed']/following-sibling::p")
    private WebElement confirmationMessage;

    private final Header header;

    public PaymentPage(WebDriver driver) {
        super(driver);
        this.header = new Header(driver);
    }

    public Header header() {
        return header;
    }

    @Step("Verify payment page is loaded")
    public boolean isLoaded() {
        return isDisplayed(nameOnCardInput) && isDisplayed(payButton);
    }

    @Step("Submit card payment for {nameOnCard}")
    public PaymentPage submitPayment(
            String nameOnCard,
            String cardNumber,
            String cvc,
            String expiryMonth,
            String expiryYear
    ) {
        type(nameOnCardInput, nameOnCard);
        type(cardNumberInput, cardNumber);
        type(cvcInput, cvc);
        type(expiryMonthInput, expiryMonth);
        type(expiryYearInput, expiryYear);
        click(payButton);
        return this;
    }

    @Step("Verify order placed heading is displayed")
    public boolean isOrderPlaced() {
        return isDisplayed(orderPlacedHeading);
    }

    @Step("Get order confirmation message")
    public String getConfirmationMessage() {
        return getText(confirmationMessage);
    }
}
