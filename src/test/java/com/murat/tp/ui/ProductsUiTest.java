package com.murat.tp.ui;

import com.murat.tp.base.BaseUiTest;
import com.murat.tp.ui.pages.ProductDetailsPage;
import com.murat.tp.ui.pages.ProductsPage;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Products UI")
public class ProductsUiTest extends BaseUiTest {
    @Test
    public void searchProductsReturnsMatchingItems() {
        ProductsPage productsPage = homePage.header().clickProducts();
        assertThat(productsPage.isLoaded()).isTrue();

        productsPage.searchFor("Top");
        assertThat(productsPage.getHeadingText()).isEqualToIgnoringCase("SEARCHED PRODUCTS");

        List<String> names = productsPage.getProductNames();
        assertThat(names)
                .isNotEmpty()
                .anySatisfy(name -> assertThat(name).containsIgnoringCase("top"));
    }

    @Test
    public void viewFirstProductDisplaysProductDetails() {
        ProductsPage productsPage = homePage.header().clickProducts();
        assertThat(productsPage.isLoaded()).isTrue();

        String expectedName = productsPage.getProductNames().get(0);
        ProductDetailsPage detailsPage = productsPage.openProductDetails(0);

        assertThat(detailsPage.isLoaded()).isTrue();
        assertThat(detailsPage.getProductName()).isEqualTo(expectedName);
        assertThat(detailsPage.getCategory()).contains("Category:");
        assertThat(detailsPage.getPrice()).startsWith("Rs.");
        assertThat(detailsPage.hasMetadataVisible()).isTrue();
    }
}
