package com.murat.tp.ui;

import com.murat.tp.base.BaseUiTest;
import com.murat.tp.ui.pages.CartPage;
import com.murat.tp.ui.pages.ProductDetailsPage;
import com.murat.tp.ui.pages.ProductsPage;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Cart UI")
public class CartUiTest extends BaseUiTest {
    @Test
    public void addProductWithQuantityDisplaysItemInCart() {
        ProductsPage productsPage = homePage.header().clickProducts();
        ProductDetailsPage detailsPage = productsPage.openProductDetails(0);
        String expectedName = detailsPage.getProductName();

        CartPage cartPage = detailsPage
                .setQuantity(3)
                .addToCart()
                .viewCartFromModal();

        assertThat(cartPage.isLoaded()).isTrue();
        assertThat(cartPage.getProductNames()).containsExactly(expectedName);
        assertThat(cartPage.getQuantity(0)).isEqualTo(3);
    }

    @Test
    public void removeProductEmptiesCart() {
        ProductsPage productsPage = homePage.header().clickProducts();
        ProductDetailsPage detailsPage = productsPage.openProductDetails(0);

        CartPage cartPage = detailsPage
                .addToCart()
                .viewCartFromModal();

        assertThat(cartPage.isLoaded()).isTrue();
        cartPage.removeItem(0);

        assertThat(cartPage.isCartEmpty()).isTrue();
    }
}
