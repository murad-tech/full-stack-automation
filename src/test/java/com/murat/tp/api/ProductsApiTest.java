package com.murat.tp.api;

import com.murat.tp.api.clients.ProductsClient;
import com.murat.tp.api.models.ApiResponse;
import com.murat.tp.api.models.Product;
import com.murat.tp.base.BaseApiTest;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Products API")
public class ProductsApiTest extends BaseApiTest {
    @Test
    public void productsListMatchesJsonSchema() {
        String res = new ProductsClient(requestSpec).getProductsResponse();

        verifySchema(res, "schemas/products-schema.json");
    }

    @Test
    public void productsListReturnsTypedProducts() {
        ApiResponse<Product> response = new ProductsClient(requestSpec).getProducts();

        assertThat(response.getResponseCode()).isEqualTo(200);
        assertThat(response.getProducts()).isNotEmpty();
        assertThat(response.getProducts())
                .allSatisfy(product -> {
                    assertThat(product.getId()).isPositive();
                    assertThat(product.getName()).isNotBlank();
                    assertThat(product.getPrice()).isNotBlank();
                    assertThat(product.getBrand()).isNotBlank();
                });
    }

    @Test
    public void postToProductsListReturns405() {
        ApiResponse<Product> response = new ProductsClient(requestSpec).postProducts();

        assertThat(response.getResponseCode()).isEqualTo(405);
        assertThat(response.getMessage()).contains("not supported");
    }

    @Test
    public void searchProductReturnsMatchingProducts() {
        ApiResponse<Product> response = new ProductsClient(requestSpec).searchProducts("top");

        assertThat(response.getResponseCode()).isEqualTo(200);
        assertThat(response.getProducts()).isNotEmpty();
        assertThat(response.getProducts())
                .allSatisfy(product -> {
                    assertThat(product.getId()).isPositive();
                    assertThat(product.getName()).isNotBlank();
                });
    }

    @Test
    public void searchProductWithoutParamReturns400() {
        ApiResponse<Product> response = new ProductsClient(requestSpec).searchProductsWithoutParam();

        assertThat(response.getResponseCode()).isEqualTo(400);
        assertThat(response.getMessage()).contains("search_product");
    }
}
