package com.murat.tp.api.clients;

import com.murat.tp.api.models.ApiResponse;
import com.murat.tp.api.models.Brand;
import io.restassured.common.mapper.TypeRef;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class BrandsClient {
    private final RequestSpecification requestSpec;

    public BrandsClient(RequestSpecification requestSpec) {
        this.requestSpec = requestSpec;
    }

    public ApiResponse<Brand> getBrands() {
        return given()
                .spec(requestSpec)
                .when()
                .get("/brandsList")
                .then()
                .statusCode(200)
                .extract()
                .as(new TypeRef<ApiResponse<Brand>>() {});
    }

    public ApiResponse<Brand> putBrands() {
        return given()
                .spec(requestSpec)
                .when()
                .put("/brandsList")
                .then()
                .statusCode(200)
                .extract()
                .as(new TypeRef<ApiResponse<Brand>>() {});
    }
}
