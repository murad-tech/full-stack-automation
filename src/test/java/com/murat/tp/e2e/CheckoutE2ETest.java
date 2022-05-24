package com.murat.tp.e2e;

import com.murat.tp.api.clients.AccountClient;
import com.murat.tp.api.models.ApiResponse;
import com.murat.tp.api.models.User;
import com.murat.tp.base.BaseUiTest;
import com.murat.tp.data.UserFactory;
import com.murat.tp.ui.pages.CartPage;
import com.murat.tp.ui.pages.CheckoutPage;
import com.murat.tp.ui.pages.HomePage;
import com.murat.tp.ui.pages.PaymentPage;
import com.murat.tp.ui.pages.ProductDetailsPage;
import io.qameta.allure.Feature;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Hybrid E2E Checkout")
public class CheckoutE2ETest extends BaseUiTest {
    private AccountClient accountClient;
    private User user;
    private boolean userCreated;

    @BeforeMethod
    public void setUpUser() {
        accountClient = new AccountClient();
        user = UserFactory.randomUser();
        userCreated = false;
    }

    @AfterMethod(alwaysRun = true)
    public void cleanUpUser() {
        if (userCreated && user != null) {
            accountClient.deleteAccount(user.getEmail(), user.getPassword());
        }
    }

    @Test
    public void apiSignupUiCheckoutAndPayThenApiDelete() {
        ApiResponse<User> created = accountClient.createAccount(user);
        assertThat(created.getResponseCode()).isEqualTo(201);
        userCreated = true;

        HomePage loggedInHome = homePage.header()
                .clickSignupLogin()
                .loginAs(user.getEmail(), user.getPassword());
        assertThat(loggedInHome.header().isLoggedIn()).isTrue();
        assertThat(loggedInHome.header().getLoggedInUsername()).isEqualTo(user.getName());

        ProductDetailsPage detailsPage = loggedInHome.header()
                .clickProducts()
                .openProductDetails(0);
        String productName = detailsPage.getProductName();

        CartPage cartPage = detailsPage
                .addToCart()
                .viewCartFromModal();
        assertThat(cartPage.isLoaded()).isTrue();
        assertThat(cartPage.getProductNames()).contains(productName);

        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        assertThat(checkoutPage.isLoaded()).isTrue();
        assertThat(checkoutPage.getDeliveryAddressText())
                .contains(user.getFirstName(), user.getLastName(), user.getAddress1(), user.getCity());
        assertThat(checkoutPage.getBillingAddressText())
                .contains(user.getFirstName(), user.getLastName(), user.getAddress1(), user.getCity());

        PaymentPage paymentPage = checkoutPage
                .enterComment("Hybrid E2E automated order")
                .placeOrder();
        assertThat(paymentPage.isLoaded()).isTrue();

        paymentPage.submitPayment(
                user.getName(),
                "4111111111111111",
                "311",
                "12",
                "2029"
        );
        assertThat(paymentPage.isOrderPlaced()).isTrue();
        assertThat(paymentPage.getConfirmationMessage())
                .contains("Congratulations! Your order has been confirmed!");

        ApiResponse<User> deleted = accountClient.deleteAccount(user.getEmail(), user.getPassword());
        userCreated = false;
        assertThat(deleted.getResponseCode()).isEqualTo(200);
        assertThat(deleted.getMessage()).isEqualTo("Account deleted!");
    }
}
