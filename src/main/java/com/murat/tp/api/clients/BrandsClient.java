package com.murat.tp.api.clients;

import com.murat.tp.api.models.ApiResponse;
import com.murat.tp.api.models.Brand;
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

    public String getBrandsResponse() {
        return get("/brandsList").asString();
    }

    public ApiResponse<Brand> getBrands() {
        return get("/brandsList").as(BRAND_RESPONSE);
    }

    public ApiResponse<Brand> putBrands() {
        return put("/brandsList").as(BRAND_RESPONSE);
    }
}
