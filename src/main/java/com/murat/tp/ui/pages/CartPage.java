package com.murat.tp.ui.pages;

import com.murat.tp.ui.components.Header;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends BasePage {
    @FindBy(id = "cart_info_table")
    private WebElement cartTable;

    @FindBy(css = "#cart_info_table tbody tr .cart_description h4 a")
    private List<WebElement> productNames;

    @FindBy(css = "#cart_info_table tbody tr .cart_quantity button")
    private List<WebElement> productQuantities;

    @FindBy(css = "#cart_info_table tbody tr a.cart_quantity_delete")
    private List<WebElement> deleteButtons;

    @FindBy(id = "empty_cart")
    private WebElement emptyCartBanner;

    @FindBy(css = "a.check_out")
    private WebElement proceedToCheckoutButton;

    private final Header header;

    public CartPage(WebDriver driver) {
        super(driver);
        this.header = new Header(driver);
    }

    public Header header() {
        return header;
    }

    @Step("Verify cart page is loaded")
    public boolean isLoaded() {
        return isDisplayed(cartTable);
    }

    @Step("Get product names in cart")
    public List<String> getProductNames() {
        return waitAllVisible(productNames).stream()
                .map(el -> el.getText().trim())
                .toList();
    }

    @Step("Get quantity for cart item at index {index}")
    public int getQuantity(int index) {
        List<WebElement> quantities = waitAllVisible(productQuantities);
        return Integer.parseInt(getText(quantities.get(index)));
    }

    @Step("Remove cart item at index {index}")
    public CartPage removeItem(int index) {
        List<WebElement> buttons = waitAllVisible(deleteButtons);
        click(buttons.get(index));
        return this;
    }

    @Step("Verify cart is empty")
    public boolean isCartEmpty() {
        return isDisplayed(emptyCartBanner);
    }

    @Step("Proceed to checkout from cart")
    public CheckoutPage proceedToCheckout() {
        click(proceedToCheckoutButton);
        return new CheckoutPage(driver);
    }
}
