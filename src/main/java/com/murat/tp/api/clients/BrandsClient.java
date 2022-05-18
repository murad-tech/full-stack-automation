package com.murat.tp.api.clients;

import com.murat.tp.api.models.ApiResponse;
import com.murat.tp.api.models.Brand;
import io.qameta.allure.Step;
import io.restassured.common.mapper.TypeRef;
import io.restassured.specification.RequestSpecification;

public class BrandsClient extends RestClient {
    private static final TypeRef<ApiResponse<Brand>> BRAND_RESPONSE = new TypeRef<>() {};

    public BrandsClient() {
        super();
    }

    public BrandsClient(RequestSpecification requestSpec) {
        super(requestSpec);
    }

    @Step("Get brands raw response")
    public String getBrandsResponse() {
        return get("/brandsList").asString();
    }

    @Step("Get all brands")
    public ApiResponse<Brand> getBrands() {
        return get("/brandsList").as(BRAND_RESPONSE);
    }

    @Step("PUT to brands list")
    public ApiResponse<Brand> putBrands() {
        return put("/brandsList").as(BRAND_RESPONSE);
    }
}
