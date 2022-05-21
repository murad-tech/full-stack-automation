package com.murat.tp.ui.pages;

import com.murat.tp.ui.components.Header;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
    @FindBy(css = ".login-form h2")
    private WebElement loginHeading;

    @FindBy(css = "input[data-qa='login-email']")
    private WebElement emailInput;

    @FindBy(css = "input[data-qa='login-password']")
    private WebElement passwordInput;

    @FindBy(css = "button[data-qa='login-button']")
    private WebElement loginButton;

    @FindBy(css = ".login-form p")
    private WebElement errorMessage;

    private final Header header;

    public LoginPage(WebDriver driver) {
        super(driver);
        this.header = new Header(driver);
    }

    public Header header() {
        return header;
    }

    @Step("Verify login page is loaded")
    public boolean isLoaded() {
        return isDisplayed(loginHeading) && isDisplayed(emailInput);
    }

    @Step("Enter login email: {email}")
    public LoginPage enterEmail(String email) {
        type(emailInput, email);
        return this;
    }

    @Step("Enter login password")
    public LoginPage enterPassword(String password) {
        type(passwordInput, password);
        return this;
    }

    @Step("Log in with valid credentials for {email}")
    public HomePage loginAs(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        click(loginButton);
        return new HomePage(driver);
    }

    @Step("Attempt login with invalid credentials for {email}")
    public LoginPage loginExpectingError(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        click(loginButton);
        return this;
    }

    @Step("Get login error message")
    public String getErrorMessage() {
        return getText(errorMessage);
    }
}
