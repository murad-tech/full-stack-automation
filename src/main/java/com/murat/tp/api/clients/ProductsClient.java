package com.murat.tp.api.clients;

import com.murat.tp.api.models.ApiResponse;
import com.murat.tp.api.models.Product;
import io.qameta.allure.Step;
import io.restassured.common.mapper.TypeRef;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class ProductsClient extends RestClient {
    private static final TypeRef<ApiResponse<Product>> PRODUCT_RESPONSE = new TypeRef<>() {};

    public ProductsClient() {
        super();
    }

    public ProductsClient(RequestSpecification requestSpec) {
        super(requestSpec);
    }

    @Step("Get products raw response")
    public String getProductsResponse() {
        return get("/productsList").asString();
    }

    @Step("Get all products")
    public ApiResponse<Product> getProducts() {
        return get("/productsList").as(PRODUCT_RESPONSE);
    }

    @Step("POST to products list")
    public ApiResponse<Product> postProducts() {
        return post("/productsList").as(PRODUCT_RESPONSE);
    }

    @Step("Search products for: {query}")
    public ApiResponse<Product> searchProducts(String query) {
        return post("/searchProduct", Map.of("search_product", query)).as(PRODUCT_RESPONSE);
    }

    @Step("Search products without parameter")
    public ApiResponse<Product> searchProductsWithoutParam() {
        return post("/searchProduct").as(PRODUCT_RESPONSE);
    }
}
