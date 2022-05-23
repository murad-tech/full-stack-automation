package com.murat.tp.ui.components;

import com.murat.tp.ui.pages.BasePage;
import com.murat.tp.ui.pages.CartPage;
import com.murat.tp.ui.pages.HomePage;
import com.murat.tp.ui.pages.LoginPage;
import com.murat.tp.ui.pages.ProductsPage;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Header extends BasePage {
    @FindBy(css = "header#header .logo img")
    private WebElement logo;

    @FindBy(css = "header#header .shop-menu")
    private WebElement navMenu;

    @FindBy(css = "header#header a[href='/']")
    private WebElement homeLink;

    @FindBy(css = "header#header a[href='/products']")
    private WebElement productsLink;

    @FindBy(css = "header#header a[href='/view_cart']")
    private WebElement cartLink;

    @FindBy(css = "header#header a[href='/login']")
    private WebElement loginLink;

    @FindBy(css = "header#header a[href='/logout']")
    private WebElement logoutLink;

    @FindBy(xpath = "//header[@id='header']//a[contains(., 'Logged in as')]/b")
    private WebElement loggedInUser;

    public Header(WebDriver driver) {
        super(driver);
    }

    @Step("Verify header logo is displayed")
    public boolean isLogoDisplayed() {
        return isDisplayed(logo);
    }

    @Step("Verify header navigation menu is visible")
    public boolean isNavMenuDisplayed() {
        return isDisplayed(navMenu);
    }

    @Step("Verify Signup / Login link is visible")
    public boolean isLoginLinkVisible() {
        return isDisplayed(loginLink);
    }

    @Step("Verify user is logged in")
    public boolean isLoggedIn() {
        return isDisplayed(loggedInUser);
    }

    @Step("Get logged in username from header")
    public String getLoggedInUsername() {
        return getText(loggedInUser);
    }

    @Step("Click Home in header")
    public HomePage clickHome() {
        click(homeLink);
        return new HomePage(driver);
    }

    @Step("Click Products in header")
    public ProductsPage clickProducts() {
        click(productsLink);
        return new ProductsPage(driver);
    }

    @Step("Click Cart in header")
    public CartPage clickCart() {
        click(cartLink);
        return new CartPage(driver);
    }

    @Step("Click Signup / Login in header")
    public LoginPage clickSignupLogin() {
        click(loginLink);
        return new LoginPage(driver);
    }

    @Step("Click Logout in header")
    public LoginPage clickLogout() {
        click(logoutLink);
        return new LoginPage(driver);
    }
}
