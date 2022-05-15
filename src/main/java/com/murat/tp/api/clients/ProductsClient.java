package com.murat.tp.api.clients;

import com.murat.tp.api.models.ApiResponse;
import com.murat.tp.api.models.Product;
import io.restassured.common.mapper.TypeRef;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class ProductsClient {
    private final RequestSpecification requestSpec;

    public ProductsClient(RequestSpecification requestSpec) {
        this.requestSpec = requestSpec;
    }

    public ApiResponse<Product> getProducts() {
        return given()
                .spec(requestSpec)
                .when()
                .get("/productsList")
                .then()
                .statusCode(200)
                .extract()
                .as(new TypeRef<ApiResponse<Product>>() {});
    }

    public ApiResponse<Product> postProducts() {
        return given()
                .spec(requestSpec)
                .when()
                .post("/productsList")
                .then()
                .statusCode(200)
                .extract()
                .as(new TypeRef<ApiResponse<Product>>() {});
    }

    public ApiResponse<Product> searchProducts(String query) {
        return given()
                .spec(requestSpec)
                .formParam("search_product", query)
                .when()
                .post("/searchProduct")
                .then()
                .statusCode(200)
                .extract()
                .as(new TypeRef<ApiResponse<Product>>() {});
    }

    public ApiResponse<Product> searchProductsWithoutParam() {
        return given()
                .spec(requestSpec)
                .when()
                .post("/searchProduct")
                .then()
                .statusCode(200)
                .extract()
                .as(new TypeRef<ApiResponse<Product>>() {});
    }
}
